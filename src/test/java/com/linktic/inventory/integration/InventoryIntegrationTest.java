
package com.linktic.inventory.integration;

import com.linktic.inventory.entity.Inventory;
import com.linktic.inventory.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class InventoryIntegrationTest {

    @Autowired
    private InventoryRepository repository;

    @Test
    void contextLoadsAndSaveInventory() {
        Inventory inv = new Inventory();
        inv.setQuantity(5);
        Inventory saved = repository.save(inv);
        assertThat(saved.getId()).isNotNull();
    }
}
