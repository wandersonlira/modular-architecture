package com.example.order.domain.services;

import com.example.order.domain.entities.Order;

public abstract class IRegisterOrder {

    protected abstract Order registerOrder(Order order);
}
