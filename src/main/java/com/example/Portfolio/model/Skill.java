package com.example.Portfolio.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a single skill.
 * category = "PROFESSIONAL" or "LANGUAGE"
 */
@Data
@NoArgsConstructor
@Entity
@Table(name = "skill")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Skill name, e.g. "Java", "Spring Boot", "React" */
    @Column(name = "skill_name", nullable = false, length = 100)
    private String skillName;

    /**
     * Category:
     *  "PROFESSIONAL" → shown in Professional Skills block
     *  "LANGUAGE"     → shown in Programming Languages block
     */
    @Column(nullable = false, length = 50)
    private String category = "PROFESSIONAL";

    @Column(name = "display_order")
    private Integer displayOrder = 0;
}