package com.sheri.warehouse.orders;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/priority/inorder")
    public List<Order> getOrdersByPriority() {
        return orderService.getOrdersByPriority();
    }

    @GetMapping("/priority/highest")
    public ResponseEntity<Order> getHighestPriorityOrder() {
        return ResponseEntity.of(orderService.getHighestPriorityOrder());
    }

    @GetMapping("/priority/lowest")
    public ResponseEntity<Order> getLowestPriorityOrder() {
        return ResponseEntity.of(orderService.getLowestPriorityOrder());
    }
}
