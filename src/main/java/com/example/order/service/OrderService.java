package com.example.order.service;

import org.springframework.stereotype.Service;
import com.example.order.model.Order;

@Service
public class OrderService {

    public Order createOrder(Order order) {
        // Implement logic to save order
        return order;
    }

    public double applyDiscount(Order order, double discount) {
        // Logic to apply discount on order
        return order.getQuantity() * (1 - discount);
    }
}