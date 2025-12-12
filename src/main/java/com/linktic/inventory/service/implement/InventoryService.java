package com.linktic.inventory.service.implement;

import com.linktic.inventory.client.ProductClient;
import com.linktic.inventory.dto.ProductDto;
import com.linktic.inventory.entity.Inventory;
import com.linktic.inventory.exception.GeneralException;
import com.linktic.inventory.exception.NotFoundException;
import com.linktic.inventory.repository.InventoryRepository;
import com.linktic.inventory.service.IInventoryService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class InventoryService implements IInventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductClient productClient;

    @Override
    public Inventory obtainInventory(Long idProduct) throws NotFoundException {

        log.info("Inventory will be consulted by id {}", idProduct);
        Optional<Inventory> inventoryOptional = inventoryRepository.findById(idProduct);

        if(inventoryOptional.isEmpty()) {
            // the service is called to check if the product exists
            log.info("Calling products service to check if the product with ID {} exists", idProduct);
            try {
                productClient.getProductById(idProduct);
            } catch (WebClientResponseException e) {
                throw new NotFoundException(e.getResponseBodyAsString());
            }


            // If the product exists, the inventory is created at zero and said inventory is returned
            log.info("The product with ID {} exists but the inventory does not, inventory is created at zero", idProduct);
            Inventory inventory = new Inventory();
            inventory.setId(idProduct);
            inventory.setQuantity(0);

            log.info("Inventory consulted: {}", inventory);
            return inventoryRepository.save(inventory);
        }

        log.info("Inventory consulted: {}", inventoryOptional.get());
        return inventoryOptional.get();
    }

    @Override
    public Inventory updateInventory(Inventory inventory) throws NotFoundException {
        // It validates if the inventory exists
        obtainInventory(inventory.getId());

        log.info("Updating inventory with ID {}", inventory.getId());
        return inventoryRepository.save(inventory);
    }
}
