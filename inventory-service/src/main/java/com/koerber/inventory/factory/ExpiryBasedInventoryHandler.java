package com.koerber.inventory.factory;

import com.koerber.inventory.entity.InventoryBatch;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExpiryBasedInventoryHandler implements InventoryHandler {

    @Override
    public void updateInventory(List<InventoryBatch> batches, int requiredQty) {

        for (InventoryBatch batch : batches) {

            if (requiredQty <= 0) {
                break;
            }

            int available = batch.getQuantity();

            if (available <= requiredQty) {
                requiredQty -= available;
                batch.setQuantity(0);
            } else {
                batch.setQuantity(available - requiredQty);
                requiredQty = 0;
            }
        }
    }
}
