package edu.neu.csye7374.Pattern.chain;

import edu.neu.csye7374.enums.PaymentStatus;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger;

public class PaymentValidator extends OrderValidator {
    @Override
    public boolean validate(Order order) {
        if (order.getPayment().getStatus() != PaymentStatus.Completed) {
            Logger.error("Payment not completed.");
            return false;
        }
        return next == null || next.validate(order);
    }
}
