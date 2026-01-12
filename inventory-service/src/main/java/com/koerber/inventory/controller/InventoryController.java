package com.koerber.inventory.controller;

import com.koerber.inventory.dto.InventoryUpdateRequest;
import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public List<InventoryBatch> getInventory(@PathVariable Long productId) {
        return inventoryService.getInventoryByProduct(productId);
    }

    @PostMapping("/update")
    public void updateInventory(@RequestBody InventoryUpdateRequest request) {
        inventoryService.updateInventory(
                request.getProductId(),
                request.getQuantity()
        );
    }

}
