

package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger;

public class DeliveredState implements IOrderState {
    public void next(Order order) {
        Logger.warn("Order already DELIVERED. No further transitions.");
    }

    public void cancel(Order order) {
        Logger.warn("Cannot cancel. Order already DELIVERED.");
    }

    public void ship(Order order) {
        Logger.warn("Order already DELIVERED. Cannot ship again.");
    }
}