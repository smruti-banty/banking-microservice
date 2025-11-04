package com.mobank.accounts.service;

import com.mobank.accounts.domain.Customer;

import java.util.List;
import java.util.UUID;

public interface ICustomerService {
    Customer createAccount(Customer customer);

    Customer updateCustomer(long accountNumber, Customer customer);

    Customer deleteCustomer(long accountNumber);

    List<Customer> getCustomers();

    Customer getCustomerById(UUID customerId);

    Customer getCustomerByAccountNumber(long accountNumber);
}
