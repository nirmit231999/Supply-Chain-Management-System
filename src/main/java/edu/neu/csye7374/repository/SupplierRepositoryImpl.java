package edu.neu.csye7374.repository;

import edu.neu.csye7374.config.HibernateConfig;
import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.util.Logger;
import org.hibernate.*;

import java.util.List;

public class SupplierRepositoryImpl implements SupplierRepository {
    public Supplier findById(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(Supplier.class, id);
        }
    }

    public void save(Supplier supplier) {
        Transaction tx = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(supplier);
            tx.commit();
            Logger.info("Supplier saved: " + supplier.getId());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            Logger.error("Failed to save supplier: " + e.getMessage());
        }
    }

    public void update(Supplier supplier) {
        save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM Supplier", Supplier.class).list();
        }
    }
}