package com.example.Portfolio.service;

import com.example.Portfolio.model.ContactInfo;
import com.example.Portfolio.repository.ContactInfoRepository;
import org.springframework.stereotype.Service;

/**
 * Manages the single ContactInfo record (singleton pattern).
 */
@Service
public class ContactService {

    private final ContactInfoRepository contactInfoRepository;

    public ContactService(ContactInfoRepository contactInfoRepository) {
        this.contactInfoRepository = contactInfoRepository;
    }

    /** Returns the contact info, creating a default record if none exists */
    public ContactInfo getContactInfo() {
        return contactInfoRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> contactInfoRepository.save(new ContactInfo()));
    }

    /** Persists contact info updates */
    public ContactInfo save(ContactInfo contactInfo) {
        return contactInfoRepository.save(contactInfo);
    }
}