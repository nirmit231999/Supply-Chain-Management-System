package edu.neu.csye7374.Pattern.strategy;

import edu.neu.csye7374.model.OrderItem;

import java.math.BigDecimal;
import java.util.List;
import edu.neu.csye7374.util.Logger;

public class FlatRateShipping implements ShippingCostStrategy {
    @Override
    public BigDecimal calculate(List<OrderItem> items) {
        Logger.info("Calculating flat rate shipping cost.");
        return BigDecimal.valueOf(10.00);
    }
}
