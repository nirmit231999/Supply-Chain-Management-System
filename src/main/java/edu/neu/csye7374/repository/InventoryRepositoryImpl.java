package edu.neu.csye7374.repository;

import edu.neu.csye7374.config.HibernateConfig;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.util.Logger;
import org.hibernate.Transaction;
import org.hibernate.Session;

import java.util.List;

public class InventoryRepositoryImpl implements InventoryRepository {
    @Override
    public Inventory findById(int id) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Transaction tx = null;
        Inventory inventory = null;
        try {
            tx = session.beginTransaction();
            inventory = session.get(Inventory.class, id);
            tx.commit();
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return inventory;
    }

    public void update(Inventory inventory) {
        Transaction tx = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(inventory);
            tx.commit();
            Logger.info("Inventory updated: " + inventory.getId());
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) {
                tx.rollback();
            }
            Logger.error("Failed to update inventory: " + e.getMessage());
        }
    }

    public void save(Inventory inventory) {
        Transaction tx = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(inventory);
            tx.commit();
            Logger.success("Inventory saved: " + inventory.getName());
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) {
                tx.rollback();
            }
            Logger.error("Failed to save inventory: " + e.getMessage());
        }
    }

    public List<Inventory> getAllInventory() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM Inventory", Inventory.class).list();
        }
    }
}