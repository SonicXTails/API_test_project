package com.example.api_training.repository;

import com.example.api_training.model.Order;
import com.example.api_training.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findAllByUser(User user);
}