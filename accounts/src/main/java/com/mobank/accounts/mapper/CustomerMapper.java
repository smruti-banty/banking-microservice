package com.mobank.accounts.mapper;

import com.mobank.accounts.constant.AccountType;
import com.mobank.accounts.domain.Account;
import com.mobank.accounts.domain.Customer;
import com.mobank.accounts.dto.CustomerRequestDTO;
import com.mobank.accounts.dto.CustomerResponseDTO;
import com.mobank.accounts.dto.CustomerUpdateDTO;
import org.springframework.beans.BeanUtils;

public class CustomerMapper {

    public static Customer convertDTO(CustomerRequestDTO dto) {
        var customer = new Customer();
        BeanUtils.copyProperties(dto, customer);

        var account = new Account();
        account.setBranchName(dto.branchName());
        account.setAccountType(AccountType.valueOf(dto.accountType()));

        customer.setAccount(account);

        return customer;
    }

    public static Customer convertDTO(CustomerUpdateDTO dto) {
        var customer = new Customer();
        BeanUtils.copyProperties(dto, customer);

        var account = new Account();
        account.setBranchName(dto.branchName());
        account.setAccountType(AccountType.valueOf(dto.accountType()));

        customer.setAccount(account);

        return customer;
    }

    public static CustomerResponseDTO convertDTO(Customer customer) {
        var customerName = customer.getCustomerName();
        var customerEmail = customer.getCustomerEmail();
        var customerPhoneNumber = customer.getCustomerPhoneNumber();

        var account = customer.getAccount();
        var accountNumber = account.getAccountNumber();
        var accountType = account.getAccountType().name();
        var branchName = account.getBranchName();
        var balance = account.getAccountBalance();

        return new CustomerResponseDTO(accountNumber, accountType, branchName,
                balance, customerName, customerEmail, customerPhoneNumber);
    }
}
