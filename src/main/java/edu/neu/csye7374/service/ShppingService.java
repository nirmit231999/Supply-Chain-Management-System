package edu.neu.csye7374.service;

import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.Pattern.state.IOrderState;
import edu.neu.csye7374.Pattern.state.OrderStateFactory;

import edu.neu.csye7374.util.Logger;

public class ShppingService {
    public void shipOrder(Order order) {
        IOrderState currentStatus = OrderStateFactory.getStateHandler(order.getState());
        if (currentStatus != null) {
            currentStatus.ship(order);
        } else {
            Logger.error("Invalid order state. Cannot ship.");
        }
    }
}
