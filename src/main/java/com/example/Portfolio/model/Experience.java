package com.example.Portfolio.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a work experience entry in the resume section.
 */
@Data
@NoArgsConstructor
@Entity
@Table(name = "resume_experience")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display date range start, e.g. "2019" */
    @Column(name = "start_year", length = 20)
    private String startYear;

    /** Display date range end, e.g. "Present" or "2022" */
    @Column(name = "end_year", length = 20)
    private String endYear;

    /** Job title */
    @Column(nullable = false, length = 200)
    private String title;

    /** Company / Organisation name */
    @Column(nullable = false, length = 200)
    private String company;

    /** City, State / Remote */
    @Column(length = 200)
    private String location;

    /** Description of responsibilities and achievements */
    @Column(columnDefinition = "TEXT")
    private String description;

    /** Controls display order (lower number = shown first) */
    @Column(name = "display_order")
    private Integer displayOrder = 0;
}