package edu.neu.csye7374.Pattern.adapter;

import edu.neu.csye7374.model.Payment;
import edu.neu.csye7374.util.Logger;

public class PayPalAdapter implements PaymentGateway {
    @Override
    public boolean process(Payment payment) {
        Logger.info("Processing payment through PayPal for amount: " + payment.getAmount());
        // Simulate PayPal API call
        if (payment.getAmount().doubleValue() > 0) {
            Logger.success("PayPal payment successful.");
            return true;
        } else {
            Logger.error("PayPal payment failed: Invalid amount.");
            return false;
        }
    }
}