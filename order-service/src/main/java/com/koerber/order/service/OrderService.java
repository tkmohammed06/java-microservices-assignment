package com.koerber.order.service;

import com.koerber.order.dto.InventoryUpdateRequest;
import com.koerber.order.dto.OrderRequest;
import com.koerber.order.entity.OrderEntity;
import com.koerber.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository orderRepository,
                        RestTemplate restTemplate) {
        this.orderRepository = orderRepository;
        this.restTemplate = restTemplate;
    }

    public OrderEntity placeOrder(OrderRequest request) {

        // Call Inventory Service
        restTemplate.postForObject(
                "http://localhost:8081/inventory/update",
                new InventoryUpdateRequest(
                        request.getProductId(),
                        request.getQuantity()
                ),
                Void.class
        );

        OrderEntity order = new OrderEntity();
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        return orderRepository.save(order);
    }
}
