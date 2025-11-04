package com.mobank.loans.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "loans")
public record ContactInfo(String message, Map<String, String> contactInfo, List<String> onCallSupport) {
}
