package com.example.order.controller;

import org.springframework.web.bind.annotation.*;
import com.example.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;
import com.example.order.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return ResponseEntity.ok(order);
    }
    // Other methods...
}