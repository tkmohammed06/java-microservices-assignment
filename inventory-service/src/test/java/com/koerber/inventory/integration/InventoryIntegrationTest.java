package com.koerber.inventory.integration;

import com.koerber.inventory.entity.InventoryBatch;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class InventoryIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldReturnInventorySortedByExpiryDate() {

        // Call real REST endpoint
        ResponseEntity<InventoryBatch[]> response =
                restTemplate.getForEntity(
                        "/inventory/1005",
                        InventoryBatch[].class
                );

        // Verify HTTP status
        assertEquals(HttpStatus.OK, response.getStatusCode());

        InventoryBatch[] batches = response.getBody();
        assertNotNull(batches);
        assertTrue(batches.length > 1);

        // Verify sorting by expiry date
        assertTrue(
                batches[0].getExpiryDate()
                        .isBefore(batches[1].getExpiryDate())
        );
    }
}
