package com.example.order.infrastructure.persistence.entities;


import com.example.order.domain.value_objects.StatusOrder;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "name", nullable = false) private String name;
    @Column(name = "amount", nullable = false) private int amount;
    @Column(name = "totalValue", nullable = false) private BigDecimal totalValue;
    @Column(name = "statusOrder", nullable = false) private StatusOrder statusOrder;


    public OrderEntity() { }
    public OrderEntity(Long id, String name, int amount, BigDecimal totalValue, StatusOrder statusOrder) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.totalValue = totalValue;
        this.statusOrder = statusOrder;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public BigDecimal getTotalValue() {
        return totalValue;
    }
    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }
    public StatusOrder getStatusOrder() {
        return statusOrder;
    }
    public void setStatusOrder(StatusOrder statusOrder) {
        this.statusOrder = statusOrder;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderEntity that = (OrderEntity) o;
        return amount == that.amount && Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(totalValue, that.totalValue) && statusOrder == that.statusOrder;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, amount, totalValue, statusOrder);
    }


    @Override
    public String toString() {
        return "OrderEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", totalValue=" + totalValue +
                ", statusOrder=" + statusOrder +
                '}';
    }
}
