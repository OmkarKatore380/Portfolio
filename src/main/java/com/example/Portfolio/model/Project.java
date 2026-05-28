package com.example.Portfolio.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a portfolio project with optional image, video, and links.
 */
@Data
@NoArgsConstructor
@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Project display name */
    @Column(nullable = false, length = 200)
    private String name;

    /** Detailed description of the project */
    @Column(columnDefinition = "TEXT")
    private String description;

    /** Filename of uploaded thumbnail image (stored in /uploads/) */
    @Column(name = "thumbnail_image", length = 255)
    private String thumbnailImage;

    /** Optional: YouTube embed URL or link to a demo video */
    @Column(name = "video_url", length = 500)
    private String videoUrl;

    /** GitHub repository URL */
    @Column(name = "github_url", length = 300)
    private String githubUrl;

    /** Optional: live demo URL */
    @Column(name = "live_url", length = 300)
    private String liveUrl;

    /** Controls the order in which projects appear on the page */
    @Column(name = "display_order")
    private Integer displayOrder = 0;
}