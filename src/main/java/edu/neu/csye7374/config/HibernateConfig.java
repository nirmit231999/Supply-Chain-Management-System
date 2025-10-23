package edu.neu.csye7374.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateConfig {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();

                // ===== Hibernate settings for file-based H2 database =====
                configuration.setProperty("hibernate.connection.driver_class", "org.h2.Driver");
                configuration.setProperty(
                        "hibernate.connection.url",
                        "jdbc:h2:file:./data/supplychaindb;AUTO_SERVER=TRUE"
                );
                configuration.setProperty("hibernate.connection.username", "sa");
                configuration.setProperty("hibernate.connection.password", "");
                configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");

                // Automatically update schema on startup (keeps tables intact)
                configuration.setProperty("hibernate.hbm2ddl.auto", "create");

                // Optional developer settings
                configuration.setProperty("hibernate.show_sql", "true");
                configuration.setProperty("hibernate.format_sql", "true");

                // ===== Register all annotated entity classes =====
                configuration.addAnnotatedClass(edu.neu.csye7374.model.Inventory.class);
                configuration.addAnnotatedClass(edu.neu.csye7374.model.Order.class);
                configuration.addAnnotatedClass(edu.neu.csye7374.model.OrderItem.class);
                configuration.addAnnotatedClass(edu.neu.csye7374.model.Payment.class);
                configuration.addAnnotatedClass(edu.neu.csye7374.model.Supplier.class);

                // ===== Build SessionFactory =====
                ServiceRegistry serviceRegistry =
                        new StandardServiceRegistryBuilder()
                                .applySettings(configuration.getProperties())
                                .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
}
