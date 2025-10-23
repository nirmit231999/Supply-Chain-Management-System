package edu.neu.csye7374.Pattern.adapter;

import edu.neu.csye7374.model.Payment;
import edu.neu.csye7374.util.Logger;

public class StripeAdapter implements PaymentGateway {
    @Override
    public boolean process(Payment payment) {
        Logger.info("Processing payment through Stripe for amount: " + payment.getAmount());
        // Simulate Stripe API call
        if (payment.getAmount().doubleValue() > 0) {
            Logger.success("Stripe payment successful.");
            return true;
        } else {
            Logger.error("Stripe payment failed: Invalid amount.");
            return false;
        }
    }
}