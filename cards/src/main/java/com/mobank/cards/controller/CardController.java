package com.mobank.cards.controller;

import com.mobank.cards.dto.CardDTO;
import com.mobank.cards.dto.CardUpdateDTO;
import com.mobank.cards.dto.ContactInformation;
import com.mobank.cards.mapper.CardMapper;
import com.mobank.cards.service.ICardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cards")
public class CardController {
    private final ICardService service;
    private final Environment environment;
    private final ContactInformation contactInformation;
    @Value("${build.version}")
    private String buildVersion;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardDTO cardDTO(@RequestBody CardDTO dto) {
        var card = CardMapper.convertDTO(dto);
        var result = service.createCard(card);
        return CardMapper.convertDTO(result);
    }

    @PutMapping("/{accountNumber}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CardDTO cardDTO(@PathVariable long accountNumber, @RequestBody CardUpdateDTO dto) {
        var card = CardMapper.convertDTO(dto);
        var result = service.updateCard(accountNumber, card);
        return CardMapper.convertDTO(result);
    }

    @DeleteMapping("/{accountNumber}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CardDTO cardDTO(@PathVariable long accountNumber) {
        var result = service.deleteCard(accountNumber);
        return CardMapper.convertDTO(result);
    }

    @GetMapping("java-version")
    public String getJavaVersion() {
        return environment.getProperty("JAVA_HOME");
    }

    @GetMapping("build-version")
    public String getBuildVersion() {
        return buildVersion;
    }

    @GetMapping("contact-info")
    public ContactInformation contactInformation() {
        return contactInformation;
    }

    @GetMapping("/{accountNumber}")
    public CardDTO cardByAccountNumber(@PathVariable long accountNumber) {
        var result = service.getByAccountNumber(accountNumber);
        return CardMapper.convertDTO(result);
    }

    @GetMapping
    public List<CardDTO> cards() {
        var cards = service.getCards();
        return cards.stream().map(CardMapper::convertDTO).toList();
    }
}
