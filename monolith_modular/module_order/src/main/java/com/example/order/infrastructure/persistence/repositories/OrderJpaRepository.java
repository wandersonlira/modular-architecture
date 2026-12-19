package com.example.order.infrastructure.persistence.repositories;

import com.example.order.infrastructure.persistence.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> { }
