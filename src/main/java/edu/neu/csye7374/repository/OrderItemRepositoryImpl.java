package edu.neu.csye7374.repository;

import edu.neu.csye7374.config.HibernateConfig;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.util.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class OrderItemRepositoryImpl implements OrderItemRepository {
    public void save(OrderItem orderItem) {
        Transaction tx = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(orderItem);
            tx.commit();
            Logger.info("OrderItem saved: " + orderItem.getId());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            Logger.error("Failed to save order item: " + e.getMessage());
        }
    }

    public List<OrderItem> findByOrderId(int orderId) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM OrderItem WHERE order.id = :orderId", OrderItem.class)
                    .setParameter("orderId", orderId)
                    .list();
        }
    }
}
