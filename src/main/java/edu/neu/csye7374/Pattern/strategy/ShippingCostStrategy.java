package edu.neu.csye7374.Pattern.strategy;
import edu.neu.csye7374.model.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public interface ShippingCostStrategy {
    BigDecimal calculate(List<OrderItem> items);
}