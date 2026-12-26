package com.somilsharma.websitebackend.service;

import com.somilsharma.websitebackend.dto.ContactRequest;
import com.somilsharma.websitebackend.model.ContactMessage;
import com.somilsharma.websitebackend.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
    private final ContactMessageRepository repository;

    public ContactService(ContactMessageRepository repository) {
        this.repository = repository;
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
        return repository.save(contactMessage);
    }
}
