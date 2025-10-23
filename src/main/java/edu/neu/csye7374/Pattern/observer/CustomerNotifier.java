package edu.neu.csye7374.Pattern.observer;
import edu.neu.csye7374.util.Logger;


public class CustomerNotifier {
    public void notifyOrderShipped(String customerName, int orderId) {
        Logger.success("Email sent to " + customerName + ": Your order #" + orderId + " has been shipped!");
    }

    public void notifyOrderDelivered(String customerName, int orderId) {
        Logger.success("Email sent to " + customerName + ": Your order #" + orderId + " has been delivered!");
    }
}
