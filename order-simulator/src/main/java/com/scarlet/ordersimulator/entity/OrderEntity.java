package com.scarlet.ordersimulator.entity;

import com.scarlet.ordersimulator.dto.ProductDTO;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderEntity {
    private Long id;
    private ProductDTO productDTO;
    private int quantity;
    private BigDecimal price;
}