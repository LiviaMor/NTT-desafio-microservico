package com.scarlet.ordersimulator.service;


import com.scarlet.ordersimulator.client.ProductClient;
import com.scarlet.ordersimulator.dto.ProductDTO;
import com.scarlet.ordersimulator.entity.OrderEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    private final ProductClient productClient;

    private final Map<Long, OrderEntity> orders = new HashMap<>();

    public List<ProductDTO> getProducts() {
        return productClient.getProducts();
    }

    public OrderEntity simulateOrder(Long productId, int quantity) {
        var product = productClient.getProductById(productId);
        OrderEntity order = new OrderEntity();
        order.setId(System.currentTimeMillis()); // Simples ID
        order.setProductDTO(product);
        order.setQuantity(quantity);
        return order;
    }
}