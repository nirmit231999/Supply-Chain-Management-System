
package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.enums.OrderState;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger;

public class ShippedState implements IOrderState {
    public void next(Order order) {
        order.setState(OrderState.Delivered);
        Logger.info("Order moved to DELIVERED state.");
    }

    public void cancel(Order order) {
        Logger.warn("Cannot cancel. Order already SHIPPED.");
    }

    public void ship(Order order) {
        Logger.warn("Order already SHIPPED. Duplicate shipping attemot ignored.");
    }
}