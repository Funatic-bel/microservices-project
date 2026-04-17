package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final List<Order> orders = List.of(
            new Order(1L, 1L, 100.0, "EUR", List.of("Item1", "Item2")),
            new Order(2L, 1L, 50.0, "EUR", List.of("Item3"))
    );

    @GetMapping("/by-user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return orders.stream()
                .filter(o -> o.getUserId().equals(userId))
                .toList();
    }
}