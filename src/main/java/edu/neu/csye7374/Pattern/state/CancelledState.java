package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger;

public class CancelledState implements IOrderState {
    public void next(Order order) {
        Logger.warn("Order is CANCELLED. Cannot transition further.");
    }

    public void cancel(Order order) {
        Logger.warn("Order is already CANCELLED.");
    }

    public void ship(Order order) {
        Logger.error("Cannot ship. Order is CANCELLED.");
    }
}