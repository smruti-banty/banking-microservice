package com.mobank.accounts.repository;

import com.mobank.accounts.domain.Account;
import com.mobank.accounts.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    boolean existsByCustomerEmail(String customerEmail);
}
