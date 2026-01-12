package com.koerber.order.controller;

import com.koerber.order.dto.OrderRequest;
import com.koerber.order.entity.OrderEntity;
import com.koerber.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderEntity placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }
}
