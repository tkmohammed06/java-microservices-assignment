package com.koerber.inventory.service;

import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.factory.InventoryHandler;
import com.koerber.inventory.factory.InventoryHandlerFactory;
import com.koerber.inventory.repository.InventoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private InventoryHandlerFactory handlerFactory;

    @Mock
    private InventoryHandler inventoryHandler;

    @InjectMocks
    private InventoryService inventoryService;

    private List<InventoryBatch> batches;

    @BeforeEach
    void setUp() {
        InventoryBatch batch1 = new InventoryBatch();
        batch1.setBatchId(1L);
        batch1.setProductId(1005L);
        batch1.setProductName("Smartwatch");
        batch1.setQuantity(10);
        batch1.setExpiryDate(LocalDate.of(2026, 3, 31));

        InventoryBatch batch2 = new InventoryBatch();
        batch2.setBatchId(2L);
        batch2.setProductId(1005L);
        batch2.setProductName("Smartwatch");
        batch2.setQuantity(20);
        batch2.setExpiryDate(LocalDate.of(2026, 4, 24));

        batches = List.of(batch1, batch2);

    }

    @Test
    void shouldReturnInventorySortedByExpiry() {

        when(inventoryRepository.findByProductIdOrderByExpiryDateAsc(1005L))
                .thenReturn(batches);

        List<InventoryBatch> result =
                inventoryService.getInventoryByProduct(1005L);

        assertEquals(2, result.size());
        verify(inventoryRepository, times(1))
                .findByProductIdOrderByExpiryDateAsc(1005L);
    }

    @Test
    void shouldUpdateInventoryUsingHandler() {

        when(inventoryRepository.findByProductIdOrderByExpiryDateAsc(1005L))
                .thenReturn(batches);

        when(handlerFactory.getHandler()).thenReturn(inventoryHandler);

        inventoryService.updateInventory(1005L, 15);

        verify(handlerFactory, times(1)).getHandler();
        verify(inventoryHandler, times(1))
                .updateInventory(batches, 15);
        verify(inventoryRepository, times(1))
                .saveAll(batches);
    }
}
