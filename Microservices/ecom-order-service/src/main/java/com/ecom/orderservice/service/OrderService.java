package com.ecom.orderservice.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
@Service
@RequiredArgsConstructor
public class OrderService {

    private final RestClient restClient;

    public String placeOrder(String productId) {

        // Calling Inventory Microservice
        String inventoryResponse = restClient.get()
                .uri("http://localhost:8081/inventory/{id}", productId)
                .retrieve()
                .body(String.class);

        return "Order placed successfully! " + inventoryResponse;
    }
}
