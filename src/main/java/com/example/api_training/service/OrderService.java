package com.example.api_training.service;

import com.example.api_training.exception.NotFoundException;
import com.example.api_training.model.Order;
import com.example.api_training.model.User;
import com.example.api_training.repository.OrderRepository;
import com.example.api_training.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Async
    public CompletableFuture<List<Order>> getAllAsync() {
        return CompletableFuture.completedFuture(orderRepository.findAll());
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Заказ не найден: " + id));
    }

    public Order create(Long userId, Order order) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь для заказа не найден: " + userId));
        order.setUser(user);
        return orderRepository.save(order);
    }

    public Order update(Long id, Order updated) {
        Order order = getById(id);
        order.setDescription(updated.getDescription());
        order.setAmount(updated.getAmount());
        if (updated.getUser() != null && updated.getUser().getId() != null) {
            User user = userRepository.findById(updated.getUser().getId())
                    .orElseThrow(() -> new NotFoundException("Новый пользователь не найден"));
            order.setUser(user);
        }
        return orderRepository.save(order);
    }

    public void delete(Long id) {
        Order order = getById(id);
        orderRepository.delete(order);
    }
}