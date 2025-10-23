package edu.neu.csye7374.repository;

import edu.neu.csye7374.config.HibernateConfig;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.OrderItem;
import edu.neu.csye7374.util.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    public void save(Order order) {
        Transaction tx = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(order);
            tx.commit();
            Logger.success("Order saved: " + order.getId());
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) {
                tx.rollback();
            }
            Logger.error("Failed to save order: " + e.getMessage());
        }
    }

    @Override
    public Order findById(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT o FROM Order o LEFT JOIN FETCH o.items WHERE o.id = :id", Order.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    @Override
    public List<Order> getAllOrder() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM Order", Order.class).list();
        }
    }

}
