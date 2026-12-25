package com.somilsharma.websitebackend.controller;

import com.somilsharma.websitebackend.dto.ContactRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {

    @PostMapping("/contact")
    public String submit(@Valid @RequestBody ContactRequest contactRequest) {
        return "Thanks " + contactRequest.name() +", got your message! ";
    }
}
