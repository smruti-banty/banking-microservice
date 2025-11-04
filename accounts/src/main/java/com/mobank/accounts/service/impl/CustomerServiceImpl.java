package com.mobank.accounts.service.impl;

import com.mobank.accounts.domain.Customer;
import com.mobank.accounts.repository.AccountRepository;
import com.mobank.accounts.repository.CustomerRepository;
import com.mobank.accounts.service.ICustomerService;
import com.mobank.accounts.utility.RandomValue;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements ICustomerService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Customer createAccount(Customer customer) {
        if (customerRepository.existsByCustomerEmail(customer.getCustomerEmail()))
            throw new RuntimeException("Email already exists");

        var account = customer.getAccount();
        account.setAccountNumber(RandomValue.randomAccountNumber());
        account.setCustomer(customer);

        customerRepository.save(customer);

        return customer;
    }

    @Override
    public Customer updateCustomer(long accountNumber, Customer customer) {
        var existingCustomer = getCustomerByAccountNumber(accountNumber);
        existingCustomer.setCustomerName(customer.getCustomerName());

        var account = existingCustomer.getAccount();
        account.setAccountType(customer.getAccount().getAccountType());
        account.setBranchName(customer.getAccount().getBranchName());

        customerRepository.save(existingCustomer);

        return existingCustomer;
    }

    @Override
    public Customer deleteCustomer(long accountNumber) {
        var customer = getCustomerByAccountNumber(accountNumber);
        customerRepository.delete(customer);
        return customer;
    }

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(UUID customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public Customer getCustomerByAccountNumber(long accountNumber) {
        return accountRepository.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getCustomer();
    }
}
