package edu.neu.csye7374.Pattern.builder;

import edu.neu.csye7374.enums.ShippingMethod;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.model.Payment;

import java.util.List;

public class OrderBuilder {
    private final Order order;
    public OrderBuilder() {
        order = new Order();
    }
    public OrderBuilder withCustomer(String name) {
        order.setCustomerName(name);
        return this;
    }
    public OrderBuilder withShipping(ShippingMethod method) {
        order.setShippingMethod(method);
        return this;
    }
    public OrderBuilder withItems(List<OrderItem> items) {
        items.forEach(i -> i.setOrder(order));
        order.setItems(items);
        return this;
    }
    public OrderBuilder withPayment(Payment payment) {
        order.setPayment(payment);
        payment.setOrder(order);
        return this;
    }
    public Order build() {
        return order;
    }
}
