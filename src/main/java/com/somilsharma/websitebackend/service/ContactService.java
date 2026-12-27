package com.somilsharma.websitebackend.service;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
    private final ContactMessageRepository repository;
    private final EmailService emailService;

    public ContactService(
            ContactMessageRepository repository,
            EmailService emailService
    ) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public List<ContactMessage> getAll() {
        return repository.findAll();
    }

    public ContactMessage submit(ContactRequest contactRequest) {
        ContactMessage contactMessage = new ContactMessage(
                contactRequest.name(),
                contactRequest.email(),
                contactRequest.message()
        );
        ContactMessage saved = repository.save(contactMessage);
        try {
            emailService.sendContactNotification(
                    saved.getName(),
                    saved.getEmail(),
                    saved.getMessage()
            );
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return saved;
    }
}
