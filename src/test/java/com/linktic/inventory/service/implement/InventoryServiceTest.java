
package com.linktic.inventory.service.implement;

import com.linktic.inventory.client.ProductClient;
import com.linktic.inventory.dto.ProductDto;
import com.linktic.inventory.entity.Inventory;
import com.linktic.inventory.exception.NotFoundException;
import com.linktic.inventory.repository.InventoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Optional;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InventoryServiceTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductClient productClient;

    @InjectMocks
    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void obtainInventory_existing_returnsInventory() {
        Inventory inv = new Inventory();
        inv.setId(1L);
        inv.setQuantity(5);
        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(inv));

        Inventory result = inventoryService.obtainInventory(1L);
        assertThat(result.getQuantity()).isEqualTo(5);
    }

    @Test
    void obtainInventory_productExists_createsZeroInventory() {
        when(inventoryRepository.findById(2L)).thenReturn(Optional.empty());
        ProductDto p = new ProductDto();
        p.setId(2L);
        when(productClient.getProductById(2L)).thenReturn(p);
        when(inventoryRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Inventory result = inventoryService.obtainInventory(2L);
        assertThat(result.getQuantity()).isEqualTo(0);
    }

    @Test
    void obtainInventory_productNotFound_throwsNotFoundException() {
        when(inventoryRepository.findById(3L)).thenReturn(Optional.empty());
        when(productClient.getProductById(3L)).thenThrow(new WebClientResponseException(404, "No message", null, null, null));
        assertThatThrownBy(() -> inventoryService.obtainInventory(3L))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void updateInventory_success_saves() {
        Inventory inv = new Inventory();
        inv.setId(4L);
        inv.setQuantity(10);
        when(inventoryRepository.findById(4L)).thenReturn(Optional.of(inv));
        when(inventoryRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Inventory updated = inventoryService.updateInventory(inv);
        assertThat(updated.getQuantity()).isEqualTo(10);
    }
}
