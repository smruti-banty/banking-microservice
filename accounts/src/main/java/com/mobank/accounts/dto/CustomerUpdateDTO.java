package com.mobank.accounts.dto;

import com.mobank.accounts.validation.ValidAccountType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CustomerUpdateDTO(
        @NotNull(message = "Customer name should not be null")
        @NotEmpty(message = "Customer name should not be empty")
        String customerName,
        @NotNull(message = "Branch name should not be null")
        @NotEmpty(message = "Branch name should not be empty")
        String branchName,
        @NotNull(message = "Account type should not be null")
        @NotEmpty(message = "Account type must not be empty")
        @ValidAccountType
        String accountType) {

}
