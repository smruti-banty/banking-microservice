package com.mobank.accounts.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "accounts")
public record ContactInfo(String message, Map<String, String> contactInfo, List<String> onCallSupport) {
}
