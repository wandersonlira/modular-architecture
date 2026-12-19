package com.example.client.core.domain_services;

import com.example.client.core.domain.Customer;
import com.example.client.core.value_objects.StatusCustomer;

public class VerifyActivity {
    public void isActiveForOrder(Customer customer) {
        if (customer.getStatusCustomer().equals(StatusCustomer.INACTIVE)) {
            throw new IllegalArgumentException("Inactive customers cannot place new orders.");
        }
    }
}
