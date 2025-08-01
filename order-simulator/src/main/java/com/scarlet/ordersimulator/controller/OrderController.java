package com.scarlet.ordersimulator.controller;

import com.scarlet.ordersimulator.entity.OrderEntity;
import com.scarlet.ordersimulator.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/simulate")
    public OrderEntity simulateOrder(
            @RequestParam Long productId,
            @RequestParam int quantity
    ) {
        return orderService.simulateOrder(productId, quantity);
    }
}