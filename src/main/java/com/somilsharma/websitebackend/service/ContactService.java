package com.somilsharma.websitebackend.service;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactMessageRepository repository;

    public ContactService(ContactMessageRepository repository) {
        this.repository = repository;
    }

    public ContactMessage submit(ContactRequest contactRequest) {
        ContactMessage contactMessage = new ContactMessage(
                contactRequest.name(),
                contactRequest.email(),
                contactRequest.message()
        );
        return repository.save(contactMessage);
    }
}
