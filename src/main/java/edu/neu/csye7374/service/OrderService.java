package edu.neu.csye7374.service;

import edu.neu.csye7374.Pattern.state.IOrderState;
import edu.neu.csye7374.Pattern.state.OrderStateFactory;
import edu.neu.csye7374.enums.PaymentStatus;
import edu.neu.csye7374.enums.ShippingMethod;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.model.Payment;
import edu.neu.csye7374.Pattern.adapter.PayPalAdapter;
import edu.neu.csye7374.Pattern.adapter.PaymentGateway;
import edu.neu.csye7374.Pattern.adapter.StripeAdapter;
import edu.neu.csye7374.Pattern.builder.OrderBuilder;
import edu.neu.csye7374.Pattern.chain.OrderValidator;
import edu.neu.csye7374.Pattern.chain.PaymentValidator;
import edu.neu.csye7374.Pattern.chain.StockValidator;
import edu.neu.csye7374.Pattern.Command.OrderCommand;
import edu.neu.csye7374.Pattern.Command.OrderEditor;
import edu.neu.csye7374.Pattern.Command.UpdateOrderItemsCommand;
import edu.neu.csye7374.Pattern.observer.CustomerNotifier;


import edu.neu.csye7374.Pattern.strategy.FlatRateShipping;
import edu.neu.csye7374.Pattern.strategy.ShippingCostStrategy;
import edu.neu.csye7374.Pattern.strategy.WeightBasedShipping;
import edu.neu.csye7374.repository.OrderRepository;
import edu.neu.csye7374.util.Logger;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class OrderService {
    private final OrderRepository orderRepo;
    private final InventoryService inventoryService;
    private final PaymentService paymentService;

    public OrderService(OrderRepository o, InventoryService is, PaymentService ps) {
        this.inventoryService = is;
        this.paymentService = ps;
        this.orderRepo = o;
    }

    public Order createOrder(String customer, List<OrderItem> items, ShippingMethod shippingMethod, Payment payment) {
        Logger.info("Starting order creation for customer: " + customer);

        ShippingCostStrategy shippingStrategy = switch (shippingMethod) {
            case FlatRate -> new FlatRateShipping();
            case WeightBased -> new WeightBasedShipping();
        };

        BigDecimal shippingCost = shippingStrategy.calculate(items);
        BigDecimal total = shippingCost.add(BigDecimal.valueOf(
                items.stream().mapToInt(i -> i.getQuantity() * 100).sum()));

        Order order = new OrderBuilder()
                .withCustomer(customer)
                .withShipping(shippingMethod)
                .withItems(items)
                .withPayment(payment)
                .build();

        order.setTotalCost(total);
        order.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        order.setUpdatedAt(order.getCreatedAt());

        // First, validate stock availability
        OrderValidator stockValidator = new StockValidator();
        if (!stockValidator.validate(order)) {
            Logger.warn("Stock validation failed.");
            return null;
        }

        // Process Payment
        PaymentGateway gateway = switch (payment.getPaymentMethod()) {
            case Stripe -> new StripeAdapter();
            case PayPal -> new PayPalAdapter();
        };
        // Set the payment amount before processing
        payment.setAmount(total);

        if (!gateway.process(payment)) {
            Logger.error("Payment processing failed.");
            return null;
        }

        payment.setStatus(PaymentStatus.Completed);
        payment.setTransactionDate(new Timestamp(System.currentTimeMillis()));

        // Now, validate payment completion (after processing)
        OrderValidator paymentValidator = new PaymentValidator();
        if (!paymentValidator.validate(order)) {
            Logger.warn("Payment validation failed."); // This should ideally not happen if process() was successful
            return null;
        }

        // Reduce inventory
        for (OrderItem item : items) {
            Inventory product = item.getProduct();
            product.setStock(product.getStock() - item.getQuantity());
            inventoryService.updateInventory(product);
            Logger.info("Updated inventory for product: " + product.getName());
        }

        orderRepo.save(order);
        Logger.success("Order created successfully with ID: " + order.getId());
        return order;
    }

    public void updateOrderItems(int orderId, List<OrderItem> newItems) {
        Order order = orderRepo.findById(orderId);
        if (order == null) {
            Logger.error("Order not found with ID: " + orderId);
            return;
        }

        OrderEditor editor = new OrderEditor();
        OrderCommand command = new UpdateOrderItemsCommand(order, newItems, inventoryService);
        editor.executeCommand(command);
        orderRepo.save(order);
    }

    public void cancelOrder(int orderId) {
        Order order = orderRepo.findById(orderId);
        if (order == null) {
            Logger.error("Order not found.");
            return;
        }

        IOrderState status = OrderStateFactory.getStateHandler(order.getState());
        if (order.getState() == edu.neu.csye7374.enums.OrderState.Shipped || order.getState() == edu.neu.csye7374.enums.OrderState.Delivered) {
            status.cancel(order);
            return;
        }

        status.cancel(order);

        for (OrderItem item : order.getItems()) {
            Inventory product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            inventoryService.updateInventory(product);
        }

        orderRepo.save(order);
        Logger.success("Inventory restocked and order cancelled.");
    }

    public void advanceOrderState(int orderId) {
        Order order = orderRepo.findById(orderId);
        if (order == null) {
            Logger.error("Order not found.");
            return;
        }

        IOrderState status = OrderStateFactory.getStateHandler(order.getState());

        // Capture current state
        edu.neu.csye7374.enums.OrderState currentState = order.getState();

        status.next(order);
        orderRepo.save(order);

        // Notify customer if order is shipped or delivered
        if (currentState == edu.neu.csye7374.enums.OrderState.Pending && order.getState() == edu.neu.csye7374.enums.OrderState.Shipped) {
            new CustomerNotifier().notifyOrderShipped(order.getCustomerName(), order.getId());
        } else if (currentState == edu.neu.csye7374.enums.OrderState.Shipped && order.getState() == edu.neu.csye7374.enums.OrderState.Delivered) {
            new CustomerNotifier().notifyOrderDelivered(order.getCustomerName(), order.getId());
        }
    }

    public Order getOrderDetails(int orderId) {
        Order order = orderRepo.findById(orderId);
        if (order == null) {
            Logger.error("Order not found.");
        }
        return order;
    }

    public List<Order> getAllOrders() {
        List<Order> orderList = orderRepo.getAllOrder();
        if (orderList == null) {
            Logger.error("No Order not found.");
        }
        return orderList;
    }

    public void printOrderSummaryList(List<Order> orderList) {
        Logger.success("\n========== ORDER SUMMARY LIST ==========");
        Logger.success(String.format("%-10s %-20s %-10s %-12s %-10s %-19s",
                "Order ID", "Customer", "Status", "Total Cost", "Shipping", "Created At"));
        Logger.success("------------------------------------------------------------------------------------");

        for (Order o : orderList) {
            Logger.success(String.format("%-10d %-20s %-10s $%-11.2f %-10s %-19s",
                    o.getId(),
                    o.getCustomerName(),
                    o.getState(),
                    o.getTotalCost(),
                    o.getShippingMethod(),
                    o.getCreatedAt()));
        }

        Logger.success("========================================\n");
    }
}