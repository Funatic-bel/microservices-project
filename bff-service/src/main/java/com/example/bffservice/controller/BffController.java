package com.example.bffservice.controller;

import com.example.bffservice.model.*;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String USER_URL = "http://localhost:8081/api/users/";
    private final String ORDER_URL = "http://localhost:8082/api/orders/by-user/";

    @GetMapping("/user/{userId}")
    public UserProfile getUserProfile(@PathVariable Long userId) {

        User user = restTemplate.getForObject(USER_URL + userId, User.class);

        ResponseEntity<List<Order>> response = restTemplate.exchange(
                ORDER_URL + userId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Order>>() {}
        );

        List<Order> orders = response.getBody();

        return new UserProfile(user, orders);
    }
}