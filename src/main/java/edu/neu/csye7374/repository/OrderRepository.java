package edu.neu.csye7374.repository;
import edu.neu.csye7374.model.Order;

import java.util.List;

public interface OrderRepository {
    void save(Order order);
    Order findById(int id);

    List<Order> getAllOrder();
}
