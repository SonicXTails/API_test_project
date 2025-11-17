package com.example.api_training.controller;

import com.example.api_training.model.Order;
import com.example.api_training.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // READ all
    @GetMapping
    public List<Order> getAll() {
        return orderService.getAll();
    }

    // ASYNC READ all
    @GetMapping("/async")
    public CompletableFuture<List<Order>> getAllAsync() {
        return orderService.getAllAsync();
    }

    // READ by id
    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    // CREATE (userId в path)
    @PostMapping("/user/{userId}")
    public ResponseEntity<Order> create(@PathVariable Long userId,
                                        @Valid @RequestBody Order order) {
        return ResponseEntity.ok(orderService.create(userId, order));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Order> update(@PathVariable Long id,
                                        @Valid @RequestBody Order order) {
        return ResponseEntity.ok(orderService.update(id, order));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}