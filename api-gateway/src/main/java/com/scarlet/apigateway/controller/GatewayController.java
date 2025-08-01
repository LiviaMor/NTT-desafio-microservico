package com.scarlet.apigateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "API Gateway");
        response.put("message", "Gateway está funcionando corretamente");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/auth-info")
    public ResponseEntity<Map<String, Object>> authInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Para acessar os endpoints protegidos, use o header:");
        response.put("header", "Authorization: Bearer microservices-token-2024");
        response.put("endpoints", Map.of(
                "produtos", "/products - Microserviço de Catálogo de Produtos",
                "pedidos", "/order - Microserviço de Simulador de Pedidos"
        ));
        return ResponseEntity.ok(response);
    }
}

