package com.example.client.application.mappers;

public record RegisterCustomerUseCaseInput(
        String name,
        String email,
        String city,
        String gender
) {}