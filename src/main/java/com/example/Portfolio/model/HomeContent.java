package com.example.Portfolio.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Stores the single "home" content record for the portfolio.
 * Only one row will ever exist (id = 1).
 */
@Data
@NoArgsConstructor
@Entity
@Table(name = "home_content")
public class HomeContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Hero badge text, e.g. "Backend · Full-Stack · Java" */
    @Column(name = "badge_text", length = 200)
    private String badgeText = "Backend · Full-Stack · Java";

    /** Greeting line, e.g. "Hi, I am Omkar Katore" */
    @Column(name = "subtitle", length = 200)
    private String subtitle = "Hi, I am Omkar Katore";

    /** Big headline in hero section */
    @Column(name = "headline", length = 500)
    private String headline = "Building robust and scalable systems";

    /** Full name used throughout the site */
    @Column(name = "full_name", length = 100)
    private String fullName = "Omkar Katore";

    /** About section bio text */
    @Column(name = "about_text", columnDefinition = "TEXT")
    private String aboutText;

    /** Filename of the uploaded profile photo (stored in /uploads/) */
    @Column(name = "profile_image", length = 255)
    private String profileImage;

    /** Twitter / X profile URL */
    @Column(name = "twitter_url", length = 300)
    private String twitterUrl;

    /** LinkedIn profile URL */
    @Column(name = "linkedin_url", length = 300)
    private String linkedinUrl;

    /** GitHub profile URL */
    @Column(name = "github_url", length = 300)
    private String githubUrl;

    /** Path or URL to resume PDF (shown as "Download Resume") */
    @Column(name = "resume_pdf_url", length = 300)
    private String resumePdfUrl;

    /** Footer copyright text */
    @Column(name = "copyright_text", length = 200)
    private String copyrightText = "Your Portfolio 2024";
}