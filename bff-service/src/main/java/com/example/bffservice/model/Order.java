package com.example.bffservice.model;

import java.util.List;

public class Order {
    public Long id;
    public Long userId;
    public Double amount;
    public String currency;
    public List<String> items;
}