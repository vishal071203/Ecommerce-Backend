package com.ecommerce.controller;

import com.ecommerce.model.Cart;
import com.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired private CartService cartService;

    @PostMapping("/add/{productId}")
    public ResponseEntity<?> addToCart(@PathVariable Long productId, @RequestParam(defaultValue = "1") int qty, Authentication auth) {
        Cart c = cartService.addItem(auth.getName(), productId, qty);
        return ResponseEntity.ok(c);
    }

    @GetMapping
    public ResponseEntity<?> getCart(Authentication auth) {
        Cart c = cartService.getOrCreateCart(auth.getName());
        return ResponseEntity.ok(c);
    }

    @PostMapping("/clear")
    public ResponseEntity<?> clearCart(Authentication auth) {
        Cart c = cartService.clearCart(auth.getName());
        return ResponseEntity.ok(c);
    }
}
