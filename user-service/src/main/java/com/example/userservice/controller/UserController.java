package com.example.userservice.controller;

import com.example.userservice.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Map<Long, User> users = new HashMap<>();

    static {
        users.put(1L, new User(1L, "John Doe", "Belgrade", "+381123456", "john@mail.com"));
    }

    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        return users.get(userId);
    }
}