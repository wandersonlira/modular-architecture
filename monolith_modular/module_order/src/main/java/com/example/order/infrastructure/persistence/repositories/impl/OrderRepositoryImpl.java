package com.example.order.infrastructure.persistence.repositories.impl;

import com.example.order.domain.entities.Order;
import com.example.order.domain.repositories.OrderRepository;
import com.example.order.infrastructure.persistence.entities.OrderEntity;
import com.example.order.infrastructure.persistence.repositories.OrderJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final OrderJpaRepository jpaRepository;


    protected OrderRepositoryImpl(OrderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public void save(Order order) {
        OrderEntity entity = new OrderEntity(order.getId(), order.getName(), order.getAmount(), order.getTotalValue(), order.getStatusOrder());
        this.jpaRepository.save(entity);
    }

    @Override
    public Order findById(Long id) {
        throw new UnsupportedOperationException("simplified example");
    }
}
