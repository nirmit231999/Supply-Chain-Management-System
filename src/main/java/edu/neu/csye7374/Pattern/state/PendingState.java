
package edu.neu.csye7374.Pattern.state;

import edu.neu.csye7374.enums.OrderState;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.service.PaymentService;
import edu.neu.csye7374.util.Logger;

public class PendingState implements IOrderState {
    public void next(Order order) {
        order.setState(OrderState.Shipped);
        Logger.info("Order moved to SHIPPED state.");
    }
    public void cancel(Order order) {
        order.setState(OrderState.Cancelled);
        Logger.info("Order CANCELLED from PENDING state.");
    }

    public void ship(Order order){
        PaymentService paymentService = new PaymentService();
        if (paymentService.verifyPayment(order)) {
            order.setState(OrderState.Shipped);
            Logger.info("Payment verified. Order SHIPPED.");
        } else {
            Logger.error("Cannot ship. Payment not verified.");
        }
    }
}