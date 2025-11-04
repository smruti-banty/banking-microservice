package com.mobank.accounts.dto;

import com.mobank.accounts.validation.ValidAccountType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Schema(name = "Customer Creation Request", description = "DTO for creating a new customer.")
public record CustomerRequestDTO(
        @Schema(description = "The name of the customer.", example = "Smruti Nayak")
        @NotNull(message = "Customer name should not be null")
        @NotEmpty(message = "Customer name should not be empty")
        String customerName,

        @Schema(description = "The email of the customer.", example = "S@gmail.com")
        @NotNull(message = "Customer email should not be null")
        @NotEmpty(message = "Customer email should not be empty")
        String customerEmail,

        @Schema(description = "The phone number of the customer.", example = "9877654210")
        @NotNull(message = "Customer phone Number should not be null")
        @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid mobile number")
        String customerPhoneNumber,

        @Schema(description = "The password of the customer.", example = "Abc@143")
        @NotNull(message = "Customer password should not be null")
        @NotEmpty(message = "Customer password should not be empty")
        String customerPassword,

        @Schema(description = "The branch name of the customer.", example = "Uttarkul")
        @NotNull(message = "Branch name should not be null")
        @NotEmpty(message = "Branch name should not be empty")
        String branchName,

        @Schema(description = "The account type of the customer.", example = "CURRENT",
                allowableValues = {"CURRENT", "SAVING"})
        @NotNull(message = "Account type should not be null")
        @NotEmpty(message = "Account type must not be empty")
        @ValidAccountType
        String accountType) {
}
