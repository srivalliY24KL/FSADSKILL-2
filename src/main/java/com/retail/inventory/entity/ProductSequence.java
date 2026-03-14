package com.retail.inventory.entity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Product entity mapped to "products_sequence" table.
 * Uses GenerationType.SEQUENCE with a dedicated DB sequence object
 * "product_seq" (allocationSize=1 → no ID gaps in demo output).
 *
 * With H2 / PostgreSQL: a real SEQUENCE object is created.
 * With MySQL (<8): Hibernate emulates it with a table generator
 *   because MySQL < 8 does not support sequences natively.
 *
 * allocationSize=1 is set for clarity in demos; default is 50
 * (pre-fetches 50 IDs per round-trip for better performance).
 */
@Entity
@Table(name = "products_sequence")
@SequenceGenerator(
    name            = "product_seq_gen",
    sequenceName    = "product_seq",
    initialValue    = 100,          // Sequence starts at 100 – easy to spot
    allocationSize  = 1
)
public class ProductSequence {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq_gen")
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

    public ProductSequence() {}

    public ProductSequence(String name, String description, BigDecimal price, Integer quantity) {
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
            "ProductSequence [id=%d, name='%s', description='%s', price=%s, quantity=%d]",
            id, name, description, price, quantity);
    }
}
