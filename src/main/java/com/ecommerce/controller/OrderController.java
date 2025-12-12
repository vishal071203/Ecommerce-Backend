package com.ecommerce.controller;

import com.ecommerce.model.OrderEntity;
import com.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired private OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(Authentication auth) {
        OrderEntity o = orderService.createOrder(auth.getName());
        return ResponseEntity.ok(o);
    }
}
