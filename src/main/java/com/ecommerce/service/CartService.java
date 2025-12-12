package com.ecommerce.service;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public Cart getOrCreateCart(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Optional<Cart> opt = cartRepository.findByUser(user);
        if (opt.isPresent()) return opt.get();
        Cart c = new Cart();
        c.setUser(user);
        return cartRepository.save(c);
    }

    public Cart addItem(String username, Long productId, int qty) {
        Cart c = getOrCreateCart(username);
        Product p = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        CartItem item = new CartItem();
        item.setProduct(p);
        item.setQuantity(qty);
        c.getItems().add(item);
        return cartRepository.save(c);
    }

    public Cart clearCart(String username) {
        Cart c = getOrCreateCart(username);
        c.getItems().clear();
        return cartRepository.save(c);
    }
}
