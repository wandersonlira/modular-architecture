package com.example.client.application.mappers;

public record RegisterCustomerUseCaseOutput(
        String name,
        String email,
        String city,
        String gender,
        String status
) {}