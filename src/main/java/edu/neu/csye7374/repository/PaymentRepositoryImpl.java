package edu.neu.csye7374.repository;
import edu.neu.csye7374.model.Payment;
import edu.neu.csye7374.repository.PaymentRepository;
import edu.neu.csye7374.util.Logger;

public class PaymentRepositoryImpl implements PaymentRepository {
    public void save(Payment payment) {
        try {
            // TODO: Implement actual payment persistence logic
            Logger.info("Payment saved: " + payment.toString());
        } catch (Exception e) {
            Logger.error("Failed to save payment: " + e.getMessage());
        }
    }
}
