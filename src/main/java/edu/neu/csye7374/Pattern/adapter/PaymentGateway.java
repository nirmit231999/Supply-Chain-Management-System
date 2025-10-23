package edu.neu.csye7374.Pattern.adapter;

import edu.neu.csye7374.model.Payment;

public interface PaymentGateway {
    boolean process(Payment payment);
}