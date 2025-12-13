package com.linktic.inventory.controller;

import com.linktic.inventory.dto.ProductDto;
import com.linktic.inventory.entity.Inventory;
import com.linktic.inventory.service.IInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    @Autowired
    private IInventoryService iInventoryService;

    @GetMapping("/obtain/{idProduct}")
    public Inventory obtainInventory(@PathVariable Long idProduct) {
        return iInventoryService.obtainInventory(idProduct);
    }

    @PostMapping("/update")
    public Inventory updateInventory(@RequestBody Inventory inventory) {
        return iInventoryService.updateInventory(inventory);
    }

}
