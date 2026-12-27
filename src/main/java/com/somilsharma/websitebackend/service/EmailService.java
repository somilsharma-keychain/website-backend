package com.somilsharma.websitebackend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class EmailService {
    private final RestClient restClient;

    public EmailService(@Value("${resend.api-key}")  String apiKey) {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.resend.com")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .build();
    }

    public void sendContactNotification(
            String name,
            String email,
            String message
    ) {
        Map<String, Object> body = Map.of(
            "from", "Somil Sharma <hello@somil-sharma.com>",
            "to", List.of("iamsomilsharma@gmail.com"),
            "reply_to", email,
            "subject", "New message from " + name,
            "text", message
        );

        restClient.post()
                .uri("/emails")
                .body(body)
                .retrieve()
                .toBodilessEntity();
    }
}
