package com.mobank.loans.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;

public record LoanDTO(
        @Digits(integer = 10, fraction = 0, message = "Account number should be 10 digit")
        @Min(value = 1000000000, message = "Account number should have exactly 10 digits")
        long customerAccountNumber,
        @DecimalMin(value = "0.01", message = "Loan amount must be at least 0.01")
        @DecimalMax(value = "9999999999.99", message = "Loan amount cannot exceed 9999999999.99")
        double loanAmount,
        @Min(value = 1, message = "Loan tenure must be great than or equal to 1")
        @Max(value = 20, message = "Loan tenure must be less than 20")
        int loanTenure,
        @DecimalMin(value = "0.01", message = "Loan amount must be at least 0.01")
        @DecimalMax(value = "99.99", message = "Loan amount cannot exceed 99.99")
        double loanInterestRate,
        @DecimalMin(value = "0.01", message = "Loan amount must be at least 0.01")
        @DecimalMax(value = "9999999999.99", message = "Loan amount cannot exceed 9999999999.99")
        double amountPaid,
        @DecimalMin(value = "0.01", message = "Loan amount must be at least 0.01")
        @DecimalMax(value = "9999999999.99", message = "Loan amount cannot exceed 9999999999.99")
        double outstandingAmount
) {
}
