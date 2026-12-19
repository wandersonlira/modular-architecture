package com.example.order.domain.repositories;

import com.example.order.domain.entities.Order;

public interface OrderRepository {
    void save(Order order);
    Order findById(Long id);
}