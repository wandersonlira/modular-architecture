package com.example.client.application.usecases;


import com.example.client.application.abstractions.data.IAbstractionData;
import com.example.client.application.mappers.RegisterCustomerUseCaseInput;
import com.example.client.application.mappers.RegisterCustomerUseCaseOutput;
import com.example.client.application.contracts.IRegisterCustomerUseCase;
import com.example.client.core.domain.Customer;
import com.example.client.core.value_objects.Email;
import com.example.client.core.value_objects.Gender;


final class RegisterCustomerUseCase implements IRegisterCustomerUseCase {
private final IAbstractionData customerRepository;

    RegisterCustomerUseCase(IAbstractionData customerRepository) {
        this.customerRepository = customerRepository;
    }


    @Override
    public RegisterCustomerUseCaseOutput toExecute(RegisterCustomerUseCaseInput input) {
        Email email = new Email("wandersonlira@lira.com.br");
        Customer customer = new Customer(input.name(), Gender.valueOf(input.gender()), email, input.city());
//        customer.activateCustomer();
        Customer saved = this.customerRepository.save(customer);
        return new RegisterCustomerUseCaseOutput(saved.getName(), saved.getEmail(), saved.getCity(), saved.getSex().name(), saved.getStatusCustomer().toString());
    }

    @Override
    public String registerClientUseCase(Customer customer) {
        return "Hello Word: Client registered \n" +
                customer.toString();
    }
}
