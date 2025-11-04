package com.mobank.accounts.controller;

import com.mobank.accounts.domain.Account;
import com.mobank.accounts.domain.Customer;
import com.mobank.accounts.dto.ContactInfo;
import com.mobank.accounts.dto.CustomerRequestDTO;
import com.mobank.accounts.dto.CustomerResponseDTO;
import com.mobank.accounts.dto.CustomerUpdateDTO;
import com.mobank.accounts.mapper.CustomerMapper;
import com.mobank.accounts.service.ICustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Account and Customer Management",
        description = "Endpoints for performing CRUD operations on account and customer data.")
@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final ICustomerService service;
    private final ContactInfo contactInfo;
    private final Environment environment;
    @Value("${build.version}")
    private String buildVersion;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponseDTO customer(@Valid @RequestBody CustomerRequestDTO dto) {
        var customer = CustomerMapper.convertDTO(dto);
        var response = service.createAccount(customer);
        return CustomerMapper.convertDTO(response);
    }

    @PutMapping("/{accountNumber}")
    public CustomerResponseDTO updateDetails(@Valid @RequestBody CustomerUpdateDTO dto,
                                             @PathVariable long accountNumber) {
        var customer = CustomerMapper.convertDTO(dto);
        var response = service.updateCustomer(accountNumber, customer);
        return CustomerMapper.convertDTO(response);
    }

    @DeleteMapping("/{accountNumber}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CustomerResponseDTO removeCustomer(@PathVariable long accountNumber) {
        var response = service.deleteCustomer(accountNumber);
        return CustomerMapper.convertDTO(response);
    }

    @GetMapping("java-version")
    public String javaVersion() {
        return environment.getProperty("JAVA_HOME");
    }

    @GetMapping("build-version")
    public String getBuildVersion() {
        return buildVersion;
    }

    @GetMapping
    public List<CustomerResponseDTO> customers() {
        return service
                .getCustomers()
                .stream()
                .map(customer -> CustomerMapper.convertDTO(customer))
                .toList();
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO customerById(@PathVariable String id) {
        var customer = service.getCustomerById(UUID.fromString(id));
        return CustomerMapper.convertDTO(customer);
    }

    @GetMapping("/account/{number}")
    public CustomerResponseDTO customerByAccountNumber(@PathVariable("number") long accountNumber) {
        var customer = service.getCustomerByAccountNumber(accountNumber);
        return CustomerMapper.convertDTO(customer);
    }

    @GetMapping("/contact")
    public ContactInfo contactInfo() {
        return contactInfo;
    }
}
