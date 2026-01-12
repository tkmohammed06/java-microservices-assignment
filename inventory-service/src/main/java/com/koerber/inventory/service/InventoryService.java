package com.koerber.inventory.service;

import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.factory.InventoryHandlerFactory;
import com.koerber.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryHandlerFactory handlerFactory;

    public InventoryService(
            InventoryRepository inventoryRepository,
            InventoryHandlerFactory handlerFactory) {

        this.inventoryRepository = inventoryRepository;
        this.handlerFactory = handlerFactory;
    }

    public List<InventoryBatch> getInventoryByProduct(Long productId) {
        return inventoryRepository
                .findByProductIdOrderByExpiryDateAsc(productId);
    }

    @Transactional
    public void updateInventory(Long productId, int quantity) {

        List<InventoryBatch> batches =
                inventoryRepository.findByProductIdOrderByExpiryDateAsc(productId);

        handlerFactory.getHandler().updateInventory(batches, quantity);
        inventoryRepository.saveAll(batches);
    }
}
