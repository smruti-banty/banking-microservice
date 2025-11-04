package com.mobank.loans.controller;

import com.mobank.loans.dto.ContactInfo;
import com.mobank.loans.dto.LoanDTO;
import com.mobank.loans.mapper.LoanMapper;
import com.mobank.loans.service.ILoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {
    private final ILoanService service;
    private final ContactInfo contactInfo;
    @Value("${build.version}")
    private String buildVersion;

    @PostMapping
    public LoanDTO loan(@Valid @RequestBody LoanDTO dto) {
        var loan = LoanMapper.convertDTO(dto);
        var result = service.createLoan(loan);
        return LoanMapper.convertDto(result);
    }

    @PutMapping("/{accountNumber}")
    public LoanDTO loan(@Valid @RequestBody LoanDTO dto, @PathVariable long accountNumber) {
        var loan = LoanMapper.convertDTO(dto);
        var result = service.updateLoan(accountNumber, loan);
        return LoanMapper.convertDto(result);
    }

    @DeleteMapping("/{accountNumber}")
    public LoanDTO loan(@PathVariable long accountNumber) {
        var result = service.deleteLoan(accountNumber);
        return LoanMapper.convertDto(result);
    }

    @GetMapping("contact-info")
    public ContactInfo contactInfo() {
        return contactInfo;
    }

    @GetMapping("build-version")
    public String getBuildVersion() {
        return buildVersion;
    }

    @GetMapping("/{accountNumber}")
    public LoanDTO loanByAccountNumber(@PathVariable long accountNumber) {
        var result = service.getLoanByAccountNumber(accountNumber);
        return LoanMapper.convertDto(result);
    }

    @GetMapping
    public List<LoanDTO> loans() {
        var results = service.getLoans();
        return results.stream().map(LoanMapper::convertDto).toList();
    }
}
