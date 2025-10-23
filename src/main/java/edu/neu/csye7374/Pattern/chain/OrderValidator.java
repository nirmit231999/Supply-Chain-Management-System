package edu.neu.csye7374.Pattern.chain;

import edu.neu.csye7374.model.Order;

public abstract class OrderValidator {
    protected OrderValidator next;

    public void setNext(OrderValidator next) {
        this.next = next;
    }

    public abstract boolean validate(Order order);
}
