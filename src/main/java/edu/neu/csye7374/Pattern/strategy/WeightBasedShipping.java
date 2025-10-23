package edu.neu.csye7374.Pattern.strategy;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.util.Logger;

import java.math.BigDecimal;
import java.util.List;

public class WeightBasedShipping implements ShippingCostStrategy {
    @Override
    public BigDecimal calculate(List<OrderItem> items) {
        Logger.info("Calculating weight-based shipping cost.");
        int totalWeight = items.stream().mapToInt(i -> i.getQuantity() * 2).sum();
        return BigDecimal.valueOf(totalWeight * 1.5);
    }
}
