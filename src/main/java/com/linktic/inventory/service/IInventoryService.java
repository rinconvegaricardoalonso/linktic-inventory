package com.linktic.inventory.service;

import com.linktic.inventory.dto.ProductDto;
import com.linktic.inventory.entity.Inventory;
import com.linktic.inventory.exception.GeneralException;
import com.linktic.inventory.exception.NotFoundException;

public interface IInventoryService {

    public Inventory obtainInventory(Long idProduct) throws NotFoundException;

    public Inventory updateInventory(Inventory inventory) throws NotFoundException;
}
