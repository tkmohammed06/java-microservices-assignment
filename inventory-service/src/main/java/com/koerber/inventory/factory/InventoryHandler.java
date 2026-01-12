package com.koerber.inventory.factory;

import com.koerber.inventory.entity.InventoryBatch;
import java.util.List;

public interface InventoryHandler {

    void updateInventory(List<InventoryBatch> batches, int requiredQty);
}
