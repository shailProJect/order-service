package com.example.order.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class OrderController {

    @GetMapping("/orders")
    public Map<String, String> getOrders() {
        return Map.of("message", "Orders fetched successfully");
    }
}
