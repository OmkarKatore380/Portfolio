package com.example.Portfolio.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents an education entry in the resume section.
 */
@Data
@NoArgsConstructor
@Entity
@Table(name = "resume_education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_year", length = 20)
    private String startYear;

    @Column(name = "end_year", length = 20)
    private String endYear;

    /** Type of degree, e.g. "Bachelor's", "Master's" */
    @Column(name = "degree_type", length = 100)
    private String degreeType;

    /** Field of study, e.g. "Computer Science" */
    @Column(name = "field_of_study", length = 200)
    private String fieldOfStudy;

    /** Institution name */
    @Column(nullable = false, length = 200)
    private String institution;

    @Column(length = 200)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "display_order")
    private Integer displayOrder = 0;
}