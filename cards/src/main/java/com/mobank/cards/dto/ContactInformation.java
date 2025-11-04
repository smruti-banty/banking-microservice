package com.mobank.cards.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "cards")
public record ContactInformation(String message, Map<String, String> contactInfo, List<String> onCallSupport) {
}
