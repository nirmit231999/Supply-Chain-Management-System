package edu.neu.csye7374.repository;

import edu.neu.csye7374.model.OrderItem;
import java.util.List;

public interface OrderItemRepository {
    void save(OrderItem orderItem);
    List<OrderItem> findByOrderId(int orderId);
}