package edu.neu.csye7374.repository;

import edu.neu.csye7374.model.Payment;

public interface PaymentRepository {
    void save(Payment payment);
}
