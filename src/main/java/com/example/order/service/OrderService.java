package com.example.order.service;

import org.springframework.stereotype.Service;
import com.example.order.model.Order;
import org.springframework.dao.DataIntegrityViolationException;

@Service
public class OrderService {

    public Order createOrder(Order order) {
        // Handle potential exception on quantity issues
        if (order.getQuantity() <= 0) {
            throw new DataIntegrityViolationException("Quantity must be greater than 0");
        }
        // Logic to save order
        return order;
    }
}