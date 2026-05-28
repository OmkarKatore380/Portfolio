package com.example.Portfolio.config;

import com.example.Portfolio.model.ContactInfo;
import com.example.Portfolio.model.HomeContent;
import com.example.Portfolio.repository.ContactInfoRepository;
import com.example.Portfolio.repository.HomeContentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with default singleton records on first startup.
 * Runs once when the Spring context starts.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final HomeContentRepository homeContentRepository;
    private final ContactInfoRepository contactInfoRepository;

    public DataInitializer(HomeContentRepository homeContentRepository,
                           ContactInfoRepository contactInfoRepository) {
        this.homeContentRepository = homeContentRepository;
        this.contactInfoRepository = contactInfoRepository;
    }

    @Override
    public void run(String... args) {
        // Create default HomeContent if table is empty
        if (homeContentRepository.count() == 0) {
            HomeContent home = new HomeContent();
            home.setFullName("Omkar Katore");
            home.setSubtitle("Hi, I am Omkar Katore");
            home.setBadgeText("Backend · Full-Stack · Java");
            home.setHeadline("Building robust and scalable systems");
            home.setAboutText("I am a passionate software developer specializing in " +
                    "Java, Spring Boot, and full-stack web development. " +
                    "I love building robust, scalable, and maintainable systems.");
            home.setCopyrightText("Omkar Katore " + java.time.Year.now().getValue());
            homeContentRepository.save(home);
            System.out.println("✅ Default HomeContent created.");
        }

        // Create default ContactInfo if table is empty
        if (contactInfoRepository.count() == 0) {
            ContactInfo contact = new ContactInfo();
            contact.setEmail("your.email@example.com");
            contact.setPhone("+91 XXXXX XXXXX");
            contact.setAddress("Mumbai, Maharashtra, India");
            contactInfoRepository.save(contact);
            System.out.println("✅ Default ContactInfo created.");
        }
    }
}