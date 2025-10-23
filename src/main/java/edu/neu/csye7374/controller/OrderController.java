package edu.neu.csye7374.controller;

import edu.neu.csye7374.SupplyChainManager;
import edu.neu.csye7374.enums.PaymentMethod;
import edu.neu.csye7374.enums.ShippingMethod;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.model.Payment;
import edu.neu.csye7374.repository.InventoryRepository;
import edu.neu.csye7374.repository.InventoryRepositoryImpl;
import edu.neu.csye7374.service.InventoryService;
import edu.neu.csye7374.service.OrderService;
import edu.neu.csye7374.util.Logger;

import java.util.ArrayList;
import java.util.List;

public class OrderController {

    private int id;
    private final OrderService orderService;
    private final InventoryService inventoryService;

    public OrderController() {
        this.orderService = SupplyChainManager.orderService;
        this.inventoryService = SupplyChainManager.inventoryService;
    }

    /**
     * Creates an order with one or two inventory items.
     * Handles null/invalid entries gracefully and logs every step.
     */
    public Order createOrder(String name,
                             Inventory i1, Inventory i2,
                             int q1, int q2,
                             PaymentMethod pay,
                             ShippingMethod ship) {

        Logger.info("OrderController.createOrder called with:");
        Logger.info("  Customer Name: " + name);
        Logger.info("  Product 1 (Inventory object): " + (i1 != null ? i1.getId() + " - " + i1.getName() : "null"));
        Logger.info("  Quantity 1: " + q1);
        Logger.info("  Product 2 (Inventory object): " + (i2 != null ? i2.getId() + " - " + i2.getName() : "null"));
        Logger.info("  Quantity 2: " + q2);
        Logger.info("  Payment Method: " + pay);
        Logger.info("  Shipping Method: " + ship);

        // ===== Validation and safe handling =====
        if (name == null || name.trim().isEmpty()) {
            Logger.error("Customer name cannot be empty.");
            return null;
        }

        if ((i1 == null || q1 <= 0) && (i2 == null || q2 <= 0)) {
            Logger.error("No valid products or quantities provided.");
            return null;
        }

        // ===== Build valid OrderItem list =====
        List<OrderItem> orderItems = new ArrayList<>();

        if (i1 != null && q1 > 0) {
            OrderItem oi1 = new OrderItem();
            oi1.setProduct(i1);
            oi1.setQuantity(q1);
            orderItems.add(oi1);
            Logger.info("  Added OrderItem 1: " + i1.getName() + " x " + q1);
        }

        if (i2 != null && q2 > 0) {
            OrderItem oi2 = new OrderItem();
            oi2.setProduct(i2);
            oi2.setQuantity(q2);
            orderItems.add(oi2);
            Logger.info("  Added OrderItem 2: " + i2.getName() + " x " + q2);
        }

        if (orderItems.isEmpty()) {
            Logger.error("No valid order items after filtering. Cannot create order.");
            return null;
        }

        // ===== Create payment =====
        Payment payment = new Payment();
        payment.setPaymentMethod(pay);
        Logger.info("  Payment object created with method: " + payment.getPaymentMethod());

        // ===== Call service layer =====
        Order order = null;
        try {
            order = orderService.createOrder(name, orderItems, ship, payment);
        } catch (Exception e) {
            Logger.error("Exception caught during orderService.createOrder: " + e.getMessage());
            e.printStackTrace();
        }

        // ===== Handle result =====
        if (order != null) {
            Logger.success("Order placed successfully.\nOrder Details:\n" + order);
            this.id = order.getId();
            return order;
        } else {
            Logger.warn("Order could not be created. Check logs for details.");
            return null;
        }
    }

    /**
     * Demonstrates order updates (used in demo flow)
     */
    public void updateOrder() {
        Logger.info("--- Order Update Flow | Using Command Design Pattern ---");

        InventoryRepository inventoryRepo = new InventoryRepositoryImpl();
        Inventory i1 = inventoryRepo.findById(3);
        Inventory i2 = inventoryRepo.findById(4);

        if (i1 == null || i2 == null) {
            Logger.warn("Update skipped - one or more inventory items not found.");
            return;
        }

        OrderItem item1 = new OrderItem();
        item1.setProduct(i1);
        item1.setQuantity(1);

        OrderItem item2 = new OrderItem();
        item2.setProduct(i2);
        item2.setQuantity(2);

        orderService.updateOrderItems(id, List.of(item1, item2));
    }

    /**
     * Cancels an existing order by ID.
     */
    public void cancelOrder(int orderId) {
        orderService.cancelOrder(orderId);
    }

    /**
     * Tracks order state transitions (Pending → Shipped → Delivered).
     */
    public void trackOrder(int orderId) {
        orderService.advanceOrderState(orderId);
    }
}
