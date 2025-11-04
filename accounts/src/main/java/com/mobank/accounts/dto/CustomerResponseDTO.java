package com.mobank.accounts.dto;

import java.util.UUID;

public record CustomerResponseDTO(long accountNumber,
                                  String accountType,
                                  String branchName,
                                  double accountBalance,
                                  String customerName,
                                  String customerEmail,
                                  String customerPhoneNumber) {
}
