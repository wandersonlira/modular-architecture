package com.example.order.domain.entities;

import com.example.order.domain.value_objects.StatusOrder;

import java.math.BigDecimal;
import java.util.Objects;

public class Order {
    private final Long id;
    private String name;
    private int amount;
    private BigDecimal totalValue;
    private StatusOrder statusOrder;


    public Order(Long id, String name, int amount, BigDecimal totalValue, StatusOrder statusOrder) {
        if (totalValue.compareTo(BigDecimal.ZERO) <= 0
                || amount <= 0 ) {
            throw new IllegalArgumentException("The order value or amount must be greater than zero.");
        }
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.totalValue = totalValue;
        this.statusOrder = statusOrder;
    }

    public void cancel() {
        if (this.statusOrder == StatusOrder.CANCELLED) {
            throw new IllegalStateException("The order has already been cancelled");
        }
        this.statusOrder = StatusOrder.CANCELLED;
    }


    public Long getId() {
        return id;
    }
    public StatusOrder getStatusOrder() {
        return statusOrder;
    }
    public void setStatusOrder(StatusOrder statusOrder) {
        this.statusOrder = statusOrder;
    }
    public BigDecimal getTotalValue() {
        return totalValue;
    }
    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return amount == order.amount && Objects.equals(id, order.id) && Objects.equals(name, order.name) && Objects.equals(totalValue, order.totalValue) && statusOrder == order.statusOrder;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, amount, totalValue, statusOrder);
    }


    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", totalValue=" + totalValue +
                ", statusOrder=" + statusOrder +
                '}';
    }
}
