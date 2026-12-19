package com.example.client.core.repositories;

import com.example.client.core.domain.Customer;

public interface ICustomerRepository {

    Customer save(Customer customer);
//    Optional<Customer> findById(Long id);
//    void delete(Long id);
}
