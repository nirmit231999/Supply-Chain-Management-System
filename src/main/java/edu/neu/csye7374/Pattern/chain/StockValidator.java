package edu.neu.csye7374.Pattern.chain;

import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.util.Logger;

public class StockValidator extends OrderValidator {
    @Override
    public boolean validate(Order order) {
        for (OrderItem item : order.getItems()) {
            Inventory product = item.getProduct();
            if (product.getStock() < item.getQuantity()) {
                Logger.error("Insufficient stock for " + product.getName());
                return false;
            }
        }
        return next == null || next.validate(order);
    }
}
