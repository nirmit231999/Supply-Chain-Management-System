package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.model.Order;

public interface IOrderState {
    void next(Order order);
    void cancel(Order order);
    void ship(Order order);
}