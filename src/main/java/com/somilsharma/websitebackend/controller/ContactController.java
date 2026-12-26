package com.somilsharma.websitebackend.controller;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.dto.ContactResponse;
import com.somilsharma.websitebackend.exception.UnauthorizedException;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ContactController {

    private final ContactService contactService;
    private final String adminApiKey;


    public ContactController(
            ContactService contactService,
            @Value("${admin.api-key}") String adminApiKey
            ) {
        this.contactService = contactService;
        this.adminApiKey = adminApiKey;
    }

    @PostMapping("/contact")
    public ContactResponse submit(@Valid @RequestBody ContactRequest contactRequest) {
        ContactMessage saved = contactService.submit(contactRequest);
        return new ContactResponse(saved.getId(), "received");
    }


    @GetMapping("/contact")
    public List<ContactMessage> getAll(@RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        if (!apiKey.equals(adminApiKey)) {
            throw new UnauthorizedException();
        }
        return contactService.getAll();
    }
}
