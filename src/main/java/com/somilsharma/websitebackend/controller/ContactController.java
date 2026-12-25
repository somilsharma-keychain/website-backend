package com.somilsharma.websitebackend.controller;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("/contact")
    public String submit(@Valid @RequestBody ContactRequest contactRequest) {
        ContactMessage saved = contactService.submit(contactRequest);
        return "Thanks " + saved.getName() + ", your message id is " + saved.getId();
    }
}
