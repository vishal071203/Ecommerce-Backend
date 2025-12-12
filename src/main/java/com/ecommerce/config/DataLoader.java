package com.ecommerce.config;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.RoleRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner load(RoleRepository roleRepository,
                           UserRepository userRepository,
                           CategoryRepository categoryRepository,
                           ProductRepository productRepository,
                           PasswordEncoder passwordEncoder) {
        return args -> {
            Role admin = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
            Role user = roleRepository.findByName("ROLE_USER").orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

            if (!userRepository.existsByUsername("admin")) {
                User a = new User();
                a.setUsername("admin");
                a.setEmail("admin@example.com");
                a.setPassword(passwordEncoder.encode("adminpass"));
                java.util.HashSet<Role> roles = new java.util.HashSet<>();
                roles.add(admin); roles.add(user);
                a.setRoles(roles);
                userRepository.save(a);
            }

            if (!userRepository.existsByUsername("user")) {
                User u = new User();
                u.setUsername("user");
                u.setEmail("user@example.com");
                u.setPassword(passwordEncoder.encode("userpass"));
                java.util.HashSet<Role> roles2 = new java.util.HashSet<>();
                roles2.add(user);
                u.setRoles(roles2);
                userRepository.save(u);
            }

            Category electronics = categoryRepository.save(new Category("Electronics"));
            Category books = categoryRepository.save(new Category("Books"));

            Product p1 = new Product();
            p1.setName("Wireless Mouse");
            p1.setDescription("Ergonomic wireless mouse with USB receiver");
            p1.setPrice(new BigDecimal("499.00"));
            p1.setStockQuantity(150);
            p1.setCategory(electronics);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Spring Boot Cookbook");
            p2.setDescription("Practical recipes for Spring Boot applications");
            p2.setPrice(new BigDecimal("899.00"));
            p2.setStockQuantity(40);
            p2.setCategory(books);
            productRepository.save(p2);
        };
    }
}
