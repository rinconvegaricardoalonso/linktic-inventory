package com.linktic.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) representing product information exchanged between
 * layers of the application or exposed through API responses.
 * <p>
 * This class is used to decouple the internal Product entity from external
 * representations, ensuring better encapsulation, validation, and flexibility
 * when exposing product-related data.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    /**
     * Unique identifier of the product.
     * Serves as the primary key in the database.
     */
    private Long id;

    /**
     * Name of the product.
     */
    private String name;

    /**
     * Monetary price of the product.
     */
    private Long price;

    /**
     * Optional description providing details or characteristics of the product.
     */
    private String description;
}
