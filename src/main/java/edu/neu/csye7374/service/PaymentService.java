package edu.neu.csye7374.service;

import edu.neu.csye7374.enums.PaymentMethod;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.Pattern.adapter.PayPalAdapter;
import edu.neu.csye7374.Pattern.adapter.PaymentGateway;
import edu.neu.csye7374.Pattern.adapter.StripeAdapter;
import edu.neu.csye7374.util.Logger;

public class PaymentService {
    public boolean verifyPayment(Order order) {
        //getting the payment method from the order
        if (order.getPayment() == null) {
            Logger.error("Payment not found for the order.");
            return false;
        }

        //using the adapter to get the appropriate payment gateway
        PaymentMethod method = order.getPayment().getPaymentMethod();

        //directly choosing the gateway adapter
        PaymentGateway paymentGateway = switch (method) {
            case Stripe -> new StripeAdapter();
            case PayPal -> new PayPalAdapter();
            default -> throw new IllegalArgumentException("Unsupported payment method: " + method);
        };

        boolean paymentProcessed = paymentGateway.process(order.getPayment());

        if (paymentProcessed) {
            Logger.info("Payment confirmed for the order.");
            return true;
        } else {
            Logger.error("Payment not completed for the order.");
            return false;
        }

        
    }
}
