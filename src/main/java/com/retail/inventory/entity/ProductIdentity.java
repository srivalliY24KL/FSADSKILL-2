package com.retail.inventory.entity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Product entity mapped to "products_identity" table.
 * Uses GenerationType.IDENTITY – relies on the database's
 * AUTO_INCREMENT / IDENTITY column feature.
 *
 * With H2: uses IDENTITY column → IDs start at 1, increment by 1.
 * With MySQL: uses AUTO_INCREMENT.
 * With PostgreSQL: uses SERIAL / BIGSERIAL.
 *
 * NOTE: Because the DB assigns the ID after INSERT, Hibernate cannot
 * batch these inserts. Each INSERT is executed immediately.
 */
@Entity
@Table(name = "products_identity")
public class ProductIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    public ProductIdentity() {}

    public ProductIdentity(String name, String description, BigDecimal price, Integer quantity) {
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
            "ProductIdentity [id=%d, name='%s', description='%s', price=%s, quantity=%d]",
            id, name, description, price, quantity);
    }
}
