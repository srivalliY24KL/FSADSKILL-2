package com.retail.inventory.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class that builds and caches a single Hibernate SessionFactory.
 *
 * SessionFactory is thread-safe and expensive to create – it should be
 * created once for the lifetime of the application.
 */
public class HibernateUtil {

    private static final Logger log = LoggerFactory.getLogger(HibernateUtil.class);
    private static SessionFactory sessionFactory;

    // Private constructor prevents instantiation
    private HibernateUtil() {}

    /**
     * Returns the shared SessionFactory, creating it on first call.
     */
    public static synchronized SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();
                configuration.configure("hibernate.cfg.xml");   // loads from classpath

                ServiceRegistry serviceRegistry =
                    new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
                log.info("Hibernate SessionFactory initialised successfully.");

            } catch (Exception e) {
                log.error("SessionFactory creation failed: {}", e.getMessage(), e);
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    /**
     * Closes the SessionFactory (call once on application shutdown).
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            log.info("Hibernate SessionFactory closed.");
        }
    }
}
