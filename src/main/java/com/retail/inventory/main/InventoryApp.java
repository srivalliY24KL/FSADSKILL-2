package com.retail.inventory.main;

import com.retail.inventory.dao.ProductDAO;
import com.retail.inventory.entity.ProductAuto;
import com.retail.inventory.util.HibernateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entry-point for the Retail Inventory System.
 *
 * Walks through every CRUD operation using ProductDAO:
 *  1. Insert multiple products
 *  2. Retrieve a product by ID
 *  3. Retrieve all products
 *  4. Update price
 *  5. Update quantity
 *  6. Delete a discontinued product
 *  7. Verify deletion
 *
 * Run this class as a Java Application in Eclipse.
 */
public class InventoryApp {

    private static final Logger log = LoggerFactory.getLogger(InventoryApp.class);

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        printSeparator("STEP 1 – INSERT multiple products");

        ProductAuto laptop  = new ProductAuto("Dell XPS 15",
                "15.6\" OLED, Intel i9, 32GB RAM, 1TB SSD",
                new BigDecimal("129999"), 8);

        ProductAuto mouse   = new ProductAuto("Logitech MX Master 3",
                "Wireless ergonomic mouse, 4000 DPI",
                new BigDecimal("7999"), 35);

        ProductAuto monitor = new ProductAuto("LG UltraWide 34\"",
                "34-inch curved UltraWide, 144Hz, WQHD",
                new BigDecimal("54999"), 5);

        ProductAuto headset = new ProductAuto("Sony WH-1000XM5",
                "Industry-leading noise cancelling headphones",
                new BigDecimal("29999"), 20);

        ProductAuto discontinued = new ProductAuto("Old Trackball Mouse",
                "Legacy trackball – to be removed",
                new BigDecimal("499"), 0);

        Long laptopId      = dao.addProduct(laptop);
        Long mouseId       = dao.addProduct(mouse);
        Long monitorId     = dao.addProduct(monitor);
        Long headsetId     = dao.addProduct(headset);
        Long discontinuedId= dao.addProduct(discontinued);

        log.info("5 products inserted. Laptop ID = {}", laptopId);

        // ------------------------------------------------------------------
        printSeparator("STEP 2 – RETRIEVE a product by ID");

        ProductAuto fetched = dao.getProductById(laptopId);
        if (fetched != null) {
            log.info("Fetched: {}", fetched);
        }

        // ------------------------------------------------------------------
        printSeparator("STEP 3 – RETRIEVE all products");

        List<ProductAuto> allProducts = dao.getAllProducts();
        allProducts.forEach(p -> log.info("  ↳ {}", p));

        // ------------------------------------------------------------------
        printSeparator("STEP 4 – UPDATE price (monitor price drop)");

        log.info("Before update: {}", dao.getProductById(monitorId));
        dao.updatePrice(monitorId, new BigDecimal("48999"));
        log.info("After  update: {}", dao.getProductById(monitorId));

        // ------------------------------------------------------------------
        printSeparator("STEP 5 – UPDATE quantity (headset restock)");

        log.info("Before update: {}", dao.getProductById(headsetId));
        dao.updateQuantity(headsetId, 50);
        log.info("After  update: {}", dao.getProductById(headsetId));

        // ------------------------------------------------------------------
        printSeparator("STEP 6 – DELETE discontinued product");

        log.info("Deleting product id={} ({})", discontinuedId, "Old Trackball Mouse");
        dao.deleteProduct(discontinuedId);

        // ------------------------------------------------------------------
        printSeparator("STEP 7 – VERIFY deletion (should log 'not found')");

        ProductAuto shouldBeNull = dao.getProductById(discontinuedId);
        if (shouldBeNull == null) {
            log.info("Confirmed: product id={} no longer exists in the database.", discontinuedId);
        }

        // ------------------------------------------------------------------
        printSeparator("STEP 8 – Final product listing (4 products expected)");

        dao.getAllProducts().forEach(p -> log.info("  ↳ {}", p));

        // ------------------------------------------------------------------
        HibernateUtil.shutdown();
        log.info("Application finished. SessionFactory closed.");
    }

    private static void printSeparator(String title) {
        System.out.println();
        System.out.println("═".repeat(60));
        System.out.println("  " + title);
        System.out.println("═".repeat(60));
    }
}
