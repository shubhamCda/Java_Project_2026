package com.ecom.orderservice.service;


import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String placeOrder(String productId){
        return "order placed";
    }
}
