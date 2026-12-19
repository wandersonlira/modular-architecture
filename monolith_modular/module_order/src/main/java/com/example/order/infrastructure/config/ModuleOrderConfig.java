package com.example.order.infrastructure.config;

import com.example.order.applications.usecases.RegisterOrderUseCase;
import com.example.order.domain.repositories.OrderRepository;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan(basePackages = "com.example.order")
@EntityScan(basePackages = "com.example.order.infrastructure.persistence.entities")
@EnableJpaRepositories(basePackages = "com.example.order.infrastructure.persistence.repositories")
public abstract class ModuleOrderConfig {

    @Bean
    protected RegisterOrderUseCase registerOrderUseCase(OrderRepository orderRepository) {
        return new RegisterOrderUseCase(orderRepository);
    }
}