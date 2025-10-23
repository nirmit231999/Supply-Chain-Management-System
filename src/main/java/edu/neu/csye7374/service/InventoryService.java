package edu.neu.csye7374.service;

import edu.neu.csye7374.Pattern.Composite.ProductLeaf;
import edu.neu.csye7374.Pattern.Composite.Shelf;
import edu.neu.csye7374.Pattern.Composite.Warehouse;
import edu.neu.csye7374.Pattern.observer.InventorySubject;
import edu.neu.csye7374.Pattern.observer.SupplierNotifier;
import edu.neu.csye7374.Pattern.observer.WarehouseManagerNotifier;
import edu.neu.csye7374.Pattern.prototype.InventoryPrototype;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.repository.InventoryRepository;
import edu.neu.csye7374.repository.InventoryRepositoryImpl;
import edu.neu.csye7374.util.Logger;

import java.util.List;

public class InventoryService {

    private InventorySubject subject = new InventorySubject();
    private Warehouse warehouse = new Warehouse("Central Warehouse");
    private final InventoryRepository inventoryRepo;

    public InventoryService() {
        subject.addObserver(new SupplierNotifier());
        subject.addObserver(new WarehouseManagerNotifier());
        this.inventoryRepo = new InventoryRepositoryImpl();
    }

    public void addInventory(Inventory inventory) {
        if (inventory.getStock() < 20) {
            subject.notifyObservers(inventory.getName(), inventory.getStock());
        }

        inventoryRepo.save(inventory);

        Shelf shelf = new Shelf("Default Shelf");
        shelf.add(new ProductLeaf(inventory.getName(), inventory.getStock()));
        warehouse.add(shelf);

        Logger.success("Inventory item added: " + inventory.getName());
    }

    public Inventory cloneInventory(Inventory inventory) {
        InventoryPrototype prototype = new InventoryPrototype(inventory);
        return prototype.cloneInventory();
    }

    // ✅ Updated Logic: Dynamic Increase or Decrease
    public void updateStockLevel(int inventoryId, int changeAmount) {
        Inventory inventory = inventoryRepo.findById(inventoryId);
        if (inventory != null) {
            int currentStock = inventory.getStock();
            int newStock = currentStock + changeAmount; // Add or subtract depending on sign

            // Prevent negative stock
            if (newStock < 0) {
                Logger.error("Cannot update: resulting stock would be negative.");
                return;
            }

            inventory.setStock(newStock);
            inventoryRepo.update(inventory);

            // Notify if stock is low
            if (newStock < 20) {
                subject.notifyObservers(inventory.getName(), newStock);
            }

            Logger.info("Stock updated for ID " + inventoryId + " (" + inventory.getName() + 
                        "). Change: " + changeAmount + ", New stock: " + newStock);
        } else {
            Logger.error("Product not found for ID: " + inventoryId);
        }
    }

    public void displayInventoryStructure() {
        warehouse.display();
    }

    public void updateInventory(Inventory product) {
        inventoryRepo.update(product);
        Logger.info("Inventory updated for: " + product.getName());
    }

    public Inventory getItem(int id) {
        Inventory item = inventoryRepo.findById(id);
        if (item == null) {
            Logger.error("Product not found");
        }
        return item;
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepo.getAllInventory();
    }

    public void printInventoryList(List<Inventory> inventoryList) {
        Logger.info("\n========== INVENTORY LIST ==========");
        Logger.info(String.format("%-10s %-20s %-10s", "Product ID", "Name", "Stock"));
        Logger.info("----------------------------------------------");

        for (Inventory inv : inventoryList) {
            Logger.info(String.format("%-10d %-20s %-10d",
                    inv.getId(), inv.getName(), inv.getStock()));
        }

        Logger.info("==============================================\n");
    }
}
