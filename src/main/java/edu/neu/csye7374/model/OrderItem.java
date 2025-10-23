package edu.neu.csye7374.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Order_Items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    private Inventory product;

    @Column(nullable = false)
    private int quantity;

    // Constructors, getters and setters

    public OrderItem() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Inventory getProduct() {
        return product;
    }

    public void setProduct(Inventory product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("Item ID: %-3d | Product: %-20s | Qty: %-2d",
                id, product.getName(), quantity);
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
