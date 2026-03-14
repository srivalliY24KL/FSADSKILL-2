package com.retail.inventory.entity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Product entity mapped to "products_auto" table.
 * Uses GenerationType.AUTO – Hibernate picks the best strategy
 * available for the configured database.
 *
 * With H2 this resolves to a shared sequence (hibernate_sequence).
 * With MySQL it typically falls back to a table-based generator.
 */
@Entity
@Table(name = "products_auto")
public class ProductAuto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // ----------------------------------------------------------------
    // Constructors
    // ----------------------------------------------------------------

    public ProductAuto() {}

    public ProductAuto(String name, String description, BigDecimal price, Integer quantity) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.quantity    = quantity;
    }

    // ----------------------------------------------------------------
    // Getters & Setters
    // ----------------------------------------------------------------

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getName()                { return name; }
    public void setName(String name)       { this.name = name; }

    public String getDescription()                   { return description; }
    public void setDescription(String description)   { this.description = description; }

    public BigDecimal getPrice()                { return price; }
    public void setPrice(BigDecimal price)      { this.price = price; }

    public Integer getQuantity()                { return quantity; }
    public void setQuantity(Integer quantity)   { this.quantity = quantity; }

    @Override
    public String toString() {
        return String.format(
            "ProductAuto [id=%d, name='%s', description='%s', price=%s, quantity=%d]",
            id, name, description, price, quantity);
    }
}
