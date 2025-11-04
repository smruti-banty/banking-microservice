package com.mobank.loans.repository;

import com.mobank.loans.domain.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LoanRepository extends JpaRepository<Loan, UUID> {
    Optional<Loan> findByCustomerAccountNumber(long accountNumber);
}
