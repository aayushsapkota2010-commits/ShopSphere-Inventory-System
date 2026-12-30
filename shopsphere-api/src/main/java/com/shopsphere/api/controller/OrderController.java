
package com.shopsphere.api.controller;

import com.shopsphere.api.dto.OrderRequest;
import com.shopsphere.api.entity.Order;
import com.shopsphere.api.service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Place a new order
    @PostMapping
    public ResponseEntity<Order> placeOrder(
            @RequestBody OrderRequest request) {

        Order order = orderService.placeOrder(request);

        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long id) {

        Order order = orderService.getOrderById(id);

        return ResponseEntity.ok(order);
    }
}
