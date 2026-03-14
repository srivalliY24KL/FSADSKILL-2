package com.retail.inventory.main;

import com.retail.inventory.entity.ProductAuto;
import com.retail.inventory.entity.ProductIdentity;
import com.retail.inventory.entity.ProductSequence;
import com.retail.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Demonstrates the three ID generation strategies side-by-side.
 *
 * Run this class first to understand how primary key values
 * differ for AUTO, IDENTITY, and SEQUENCE strategies.
 *
 * Expected output (H2 in-memory):
 *   AUTO     → IDs: 1, 2, 3
 *   IDENTITY → IDs: 1, 2, 3  (own IDENTITY column, independent counter)
 *   SEQUENCE → IDs: 100, 101, 102  (initialValue=100 in @SequenceGenerator)
 */
public class IDStrategyDemo {

    private static final Logger log = LoggerFactory.getLogger(IDStrategyDemo.class);

    public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        // ---- AUTO strategy ----
        log.info("===== GenerationType.AUTO =====");
        try (Session s = sf.openSession()) {
            Transaction tx = s.beginTransaction();
            ProductAuto p1 = new ProductAuto("Laptop",  "15-inch laptop",       new BigDecimal("75000"), 10);
            ProductAuto p2 = new ProductAuto("Mouse",   "Wireless optical mouse",new BigDecimal("999"),   50);
            ProductAuto p3 = new ProductAuto("Monitor", "27-inch 4K monitor",   new BigDecimal("32000"), 15);
            s.save(p1); s.save(p2); s.save(p3);
            tx.commit();
            log.info("AUTO IDs → {}, {}, {}", p1.getId(), p2.getId(), p3.getId());
        }

        // ---- IDENTITY strategy ----
        log.info("===== GenerationType.IDENTITY =====");
        try (Session s = sf.openSession()) {
            Transaction tx = s.beginTransaction();
            ProductIdentity q1 = new ProductIdentity("Keyboard","Mechanical keyboard",new BigDecimal("4500"), 30);
            ProductIdentity q2 = new ProductIdentity("Webcam",  "HD webcam",           new BigDecimal("2200"), 20);
            ProductIdentity q3 = new ProductIdentity("Headset", "Noise-cancelling",    new BigDecimal("5999"), 25);
            s.save(q1); s.save(q2); s.save(q3);
            tx.commit();
            log.info("IDENTITY IDs → {}, {}, {}", q1.getId(), q2.getId(), q3.getId());
        }

        // ---- SEQUENCE strategy ----
        log.info("===== GenerationType.SEQUENCE (initialValue=100) =====");
        try (Session s = sf.openSession()) {
            Transaction tx = s.beginTransaction();
            ProductSequence r1 = new ProductSequence("USB Hub",  "7-port USB 3.0 hub", new BigDecimal("1499"), 40);
            ProductSequence r2 = new ProductSequence("SSD",      "1TB NVMe SSD",       new BigDecimal("8999"), 12);
            ProductSequence r3 = new ProductSequence("RAM",      "16GB DDR5",          new BigDecimal("6500"), 18);
            s.save(r1); s.save(r2); s.save(r3);
            tx.commit();
            log.info("SEQUENCE IDs → {}, {}, {}", r1.getId(), r2.getId(), r3.getId());
        }

        HibernateUtil.shutdown();
    }
}
