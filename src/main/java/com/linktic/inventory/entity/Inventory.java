package com.linktic.inventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity representing the inventory record of a specific product.
 * <p>
 * Maps to the "inventories" table in the database and stores the quantity
 * available for each product. Each inventory entry references a product
 * through a many-to-one relationship.
 */
@Table(name="inventories")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Inventory {

    /**
     * The product associated with this inventory entry.
     * Serves as the primary key for the inventory record, indicating that
     * each product has at most one inventory entry.
     */
    @Id
    @Column(name="product_id")
    private Long id;

    /**
     * Quantity of the product available in stock.
     */
    private Integer quantity;
}
