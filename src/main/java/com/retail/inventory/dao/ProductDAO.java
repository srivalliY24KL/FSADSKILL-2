package com.retail.inventory.dao;

import com.retail.inventory.entity.ProductAuto;
import com.retail.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/**
 * Data-Access Object for ProductAuto.
 *
 * Demonstrates all CRUD operations:
 *   CREATE  – addProduct()
 *   READ    – getProductById(), getAllProducts()
 *   UPDATE  – updatePrice(), updateQuantity()
 *   DELETE  – deleteProduct()
 *
 * Every method follows the open → beginTransaction → work → commit
 * → catch/rollback → finally-close pattern to ensure sessions are
 * always returned to the pool.
 */
public class ProductDAO {

    private static final Logger log = LoggerFactory.getLogger(ProductDAO.class);
    private final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    // ==================================================================
    //  CREATE
    // ==================================================================

    /**
     * Persists a new product and returns its generated ID.
     *
     * @param product transient ProductAuto instance
     * @return generated primary key
     */
    public Long addProduct(ProductAuto product) {
        Session session = null;
        Transaction tx = null;
        try {
            session = sessionFactory.openSession();
            tx = session.beginTransaction();
            Long id = (Long) session.save(product);
            tx.commit();
            log.info("INSERT  ➜  {}", product);
            return id;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("addProduct failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    // ==================================================================
    //  READ
    // ==================================================================

    /**
     * Fetches a single product by primary key.
     *
     * @param id primary key
     * @return ProductAuto or null when not found
     */
    public ProductAuto getProductById(Long id) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            ProductAuto product = session.get(ProductAuto.class, id);
            if (product == null) {
                log.warn("SELECT  ➜  No product found for id={}", id);
            } else {
                log.info("SELECT  ➜  {}", product);
            }
            return product;
        } catch (Exception e) {
            log.error("getProductById failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    /**
     * Returns all products ordered by ID.
     *
     * @return list of ProductAuto (may be empty)
     */
    @SuppressWarnings("unchecked")
    public List<ProductAuto> getAllProducts() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            List<ProductAuto> list = session
                .createQuery("FROM ProductAuto ORDER BY id")
                .list();
            log.info("SELECT ALL  ➜  {} products found", list.size());
            return list;
        } catch (Exception e) {
            log.error("getAllProducts failed: {}", e.getMessage(), e);
            return Collections.emptyList();
        } finally {
            if (session != null) session.close();
        }
    }

    // ==================================================================
    //  UPDATE
    // ==================================================================

    /**
     * Updates the price of a product.
     *
     * @param id       target product's primary key
     * @param newPrice new price value
     */
    public void updatePrice(Long id, BigDecimal newPrice) {
        Session session = null;
        Transaction tx = null;
        try {
            session = sessionFactory.openSession();
            tx = session.beginTransaction();
            ProductAuto product = session.get(ProductAuto.class, id);
            if (product != null) {
                product.setPrice(newPrice);
                session.update(product);
                tx.commit();
                log.info("UPDATE price  ➜  id={} newPrice={}", id, newPrice);
            } else {
                tx.rollback();
                log.warn("UPDATE price  ➜  Product id={} not found", id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("updatePrice failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    /**
     * Updates the stock quantity of a product.
     *
     * @param id          target product's primary key
     * @param newQuantity new quantity value
     */
    public void updateQuantity(Long id, Integer newQuantity) {
        Session session = null;
        Transaction tx = null;
        try {
            session = sessionFactory.openSession();
            tx = session.beginTransaction();
            ProductAuto product = session.get(ProductAuto.class, id);
            if (product != null) {
                product.setQuantity(newQuantity);
                session.update(product);
                tx.commit();
                log.info("UPDATE quantity  ➜  id={} newQuantity={}", id, newQuantity);
            } else {
                tx.rollback();
                log.warn("UPDATE quantity  ➜  Product id={} not found", id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("updateQuantity failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }

    // ==================================================================
    //  DELETE
    // ==================================================================

    /**
     * Deletes a discontinued product by its primary key.
     *
     * @param id primary key of the product to remove
     */
    public void deleteProduct(Long id) {
        Session session = null;
        Transaction tx = null;
        try {
            session = sessionFactory.openSession();
            tx = session.beginTransaction();
            ProductAuto product = session.get(ProductAuto.class, id);
            if (product != null) {
                session.delete(product);
                tx.commit();
                log.info("DELETE  ➜  id={} removed", id);
            } else {
                tx.rollback();
                log.warn("DELETE  ➜  Product id={} not found – nothing deleted", id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("deleteProduct failed: {}", e.getMessage(), e);
            throw e;
        } finally {
            if (session != null) session.close();
        }
    }
}
