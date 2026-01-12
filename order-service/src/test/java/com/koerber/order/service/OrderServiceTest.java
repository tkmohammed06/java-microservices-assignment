package com.koerber.order.service;

import com.koerber.order.dto.InventoryUpdateRequest;
import com.koerber.order.dto.OrderRequest;
import com.koerber.order.entity.OrderEntity;
import com.koerber.order.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldPlaceOrderAndCallInventoryService() {

        OrderRequest request = new OrderRequest();
        request.setProductId(1005L);
        request.setQuantity(10);

        when(orderRepository.save(any(OrderEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrderEntity result = orderService.placeOrder(request);

        verify(restTemplate, times(1))
                .postForObject(
                        eq("http://localhost:8081/inventory/update"),
                        any(InventoryUpdateRequest.class),
                        eq(Void.class)
                );

        verify(orderRepository, times(1))
                .save(any(OrderEntity.class));

        assertEquals("PLACED", result.getStatus());
        assertEquals(10, result.getQuantity());
    }
}
