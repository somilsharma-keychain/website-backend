package com.somilsharma.websitebackend.repository;

import com.somilsharma.websitebackend.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

}
