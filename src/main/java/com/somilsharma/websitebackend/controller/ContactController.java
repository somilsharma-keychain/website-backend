package com.somilsharma.websitebackend.controller;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.dto.ContactResponse;
import com.somilsharma.websitebackend.exception.UnauthorizedException;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.service.ContactService;
import com.somilsharma.websitebackend.service.RateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ContactController {

    private final ContactService contactService;
    private final String adminApiKey;
    private final RateLimiter rateLimiter;


    public ContactController(
            ContactService contactService,
            RateLimiter rateLimiter,
            @Value("${admin.api-key}") String adminApiKey
            ) {
        this.contactService = contactService;
        this.adminApiKey = adminApiKey;
        this.rateLimiter = rateLimiter;
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactResponse> submit(
            @Valid @RequestBody ContactRequest contactRequest,
            HttpServletRequest request
    ) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null) {
            ip = request.getRemoteAddr();
        } else {
            ip = ip.split(",")[0].trim();
        }
        if (!rateLimiter.isAllowed(ip)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }
        ContactMessage saved = contactService.submit(contactRequest);
        return ResponseEntity.ok(new ContactResponse(saved.getId(), "received"));
    }


    @GetMapping("/contact")
    public List<ContactMessage> getAll(@RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        if (!adminApiKey.equals(apiKey)) {
            throw new UnauthorizedException();
        }
        return contactService.getAll();
    }
}
