package com.example.order.applications.usecases;

import com.example.order.domain.entities.Order;
import com.example.order.domain.repositories.OrderRepository;


public class RegisterOrderUseCase {
    private final OrderRepository orderRepository;


    public RegisterOrderUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public Order registerOrder(Order orderDTO) {
        Order order = new Order(orderDTO.getId(), orderDTO.getName(), orderDTO.getAmount(), orderDTO.getTotalValue(), orderDTO.getStatusOrder());
        orderRepository.save(order);
        return order;
    }
}
