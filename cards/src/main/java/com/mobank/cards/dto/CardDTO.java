package com.mobank.cards.dto;


import jakarta.validation.constraints.*;

public record CardDTO(
        @Min(value = 1000000000, message = "Account number should have exactly 10 digits")
        @Digits(integer = 10, fraction = 0, message = "Account number should be 10 digit")
        long customerAccountNumber,
        @NotNull(message = "Card number should not be null")
        @Pattern(regexp = "^[0-9]{10}$", message = "Card number should be 10 digits")
        String cardNumber,
        @NotNull(message = "Card name should not be null")
        @NotEmpty(message = "Card name should not be empty")
        String cardName,
        @Digits(integer = 7, fraction = 2, message = "Card limit should 7 digit and 2 digit fraction")
        @Min(value = 1, message = "Card limit should be greater than 0")
        double cardLimit,
        @Digits(integer = 7, fraction = 2, message = "Card limit should 7 digit and 2 digit fraction")
        @Min(value = 1, message = "Card limit should be greater than 0")
        double availableLimit
) {
}
