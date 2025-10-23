package edu.neu.csye7374.Pattern.Command;

import edu.neu.csye7374.model.*;
import edu.neu.csye7374.repository.InventoryRepository;
import edu.neu.csye7374.service.InventoryService;
import edu.neu.csye7374.util.Logger;
import java.util.*;

public class  UpdateOrderItemsCommand implements OrderCommand {
    private final Order order;
    private final List<OrderItem> newItems;
    private final InventoryService inventoryService;
    private List<OrderItem> oldItems;

    public UpdateOrderItemsCommand(Order order, List<OrderItem> newItems, InventoryService inventoryService) {
        this.order = order;
        this.newItems = newItems;
        this.inventoryService = inventoryService;
    }

    @Override
    public void execute() {
        Logger.info("Executing update order command.");
        oldItems = new ArrayList<>(order.getItems());
        Logger.info("Before Update:\n" + summarizeOrderItems(oldItems));
        for (OrderItem item : oldItems) {
            Inventory product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            inventoryService.updateInventory(product);
        }

        for (OrderItem item : newItems) {
            Inventory product = item.getProduct();
            if (product.getStock() < item.getQuantity()) {
                Logger.error("Insufficient stock for " + product.getName());
                return;
            }
            product.setStock(product.getStock() - item.getQuantity());
            inventoryService.updateInventory(product);
        }

        newItems.forEach(i -> i.setOrder(order));
        order.setItems(newItems);
        Logger.success("Order updated successfully.");
        Logger.info("After Update:\n" + summarizeOrderItems(oldItems));
    }

    @Override
    public void undo() {
        Logger.info("Undoing order update command.");

        for (OrderItem item : order.getItems()) {
            Inventory product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            inventoryService.updateInventory(product);
        }

        for (OrderItem item : oldItems) {
            Inventory product = item.getProduct();
            product.setStock(product.getStock() - item.getQuantity());
            inventoryService.updateInventory(product);
        }

        order.setItems(oldItems);
        Logger.success("Undo complete. Order reverted to previous state.");
    }

    private String summarizeOrderItems(List<OrderItem> items) {
        StringBuilder sb = new StringBuilder();
        for (OrderItem item : items) {
            sb.append(String.format("Item ID: %d | Product: %s | Qty: %d | Stock Left: %d\n",
                    item.getId(),
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getStock()));
        }
        return sb.toString();
    }
}