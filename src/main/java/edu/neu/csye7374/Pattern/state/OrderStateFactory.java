package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.enums.OrderState;

public class OrderStateFactory {

    public static IOrderState getStateHandler(edu.neu.csye7374.enums.OrderState state) {
        switch (state) {
            case Pending:
                return new PendingState();
            case Shipped:
                return new ShippedState();
            case Delivered:
                return new DeliveredState();
            case Cancelled:
                return new CancelledState();
            default:
                throw new IllegalArgumentException("Unknown order state: " + state);
        }
    }
}