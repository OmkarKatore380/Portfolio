package com.example.Portfolio.service;

import com.example.Portfolio.model.HomeContent;
import com.example.Portfolio.repository.HomeContentRepository;
import org.springframework.stereotype.Service;

/**
 * Manages the single HomeContent record (singleton pattern with id=1).
 */
@Service
public class HomeService {

    private final HomeContentRepository homeContentRepository;

    public HomeService(HomeContentRepository homeContentRepository) {
        this.homeContentRepository = homeContentRepository;
    }

    /**
     * Retrieves the home content. If none exists, creates and saves a default record.
     */
    public HomeContent getHomeContent() {
        return homeContentRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> homeContentRepository.save(new HomeContent()));
    }

    /** Persists updates to the home content */
    public HomeContent save(HomeContent homeContent) {
        return homeContentRepository.save(homeContent);
    }
}