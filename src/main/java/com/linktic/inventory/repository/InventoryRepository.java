package com.linktic.inventory.repository;

import com.linktic.inventory.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for performing CRUD operations on {@link Inventory} entities.
 * <p>
 * Extends {@link JpaRepository} to provide built-in support for database actions
 * such as saving, updating, deleting, and querying inventory records.
 */
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
