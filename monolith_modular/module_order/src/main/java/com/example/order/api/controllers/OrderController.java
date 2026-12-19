package com.example.order.api.controllers;

import com.example.order.applications.usecases.RegisterOrderUseCase;
import com.example.order.domain.entities.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/order")
public class OrderController {
    private final RegisterOrderUseCase registerOrderUseCase;


    public OrderController(RegisterOrderUseCase registerOrderUseCase) {
        this.registerOrderUseCase = registerOrderUseCase;
    }


    @GetMapping(path = "/msg")
    public ResponseEntity<?> msgOrder() {
        return ResponseEntity.status(HttpStatus.OK).body("Order: Hello Word!");
    }

    @PostMapping(path = "/register")
    public ResponseEntity<?> registerOrder(@RequestBody Order order) {
        var orderRegister = this.registerOrderUseCase.registerOrder(order);
        return ResponseEntity.status(HttpStatus.OK).body(orderRegister);
    }
}
