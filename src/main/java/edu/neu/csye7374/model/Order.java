package edu.neu.csye7374.model;

import edu.neu.csye7374.enums.OrderState;
import edu.neu.csye7374.enums.ShippingMethod;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "Orders")
public class Order {

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== ORDER SUMMARY ==========\n")
                .append("Order ID       : ").append(id).append("\n")
                .append("Customer Name  : ").append(customerName).append("\n")
                .append("Order Status   : ").append(state).append("\n")
                .append("Total Cost     : $").append(totalCost).append("\n")
                .append("Shipping Method: ").append(shippingMethod).append("\n")
                .append("Created At     : ").append(createdAt).append("\n")
                .append("Updated At     : ").append(updatedAt).append("\n\n")
                .append("--- Items ---\n");

        if (items != null) {
            for (OrderItem item : items) {
                sb.append(item).append("\n");
            }
        }

        sb.append("\n--- Payment ---\n")
                .append(payment != null ? payment.toString() : "No payment info available")
                .append("\n====================================\n");

        return sb.toString();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderState state = OrderState.Pending;

    @Column(name = "total_cost", nullable = false)
    private BigDecimal totalCost;

    @Enumerated(EnumType.STRING)
    @Column(name = "shipping_method", nullable = false)
    private ShippingMethod shippingMethod;

    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at")
    private Timestamp updatedAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItem> items;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    // Constructors, getters and setters

    public Order() {
    }

    // Getters and setters for each field

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public ShippingMethod getShippingMethod() {
        return shippingMethod;
    }

    public void setShippingMethod(ShippingMethod shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}
