package com.example.Portfolio.service;

import com.example.Portfolio.model.Education;
import com.example.Portfolio.model.Experience;
import com.example.Portfolio.model.Skill;
import com.example.Portfolio.repository.EducationRepository;
import com.example.Portfolio.repository.ExperienceRepository;
import com.example.Portfolio.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Manages all resume-related data: experience, education, and skills.
 */
@Service
public class ResumeService {

    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final SkillRepository skillRepository;

    public ResumeService(ExperienceRepository experienceRepository,
                         EducationRepository educationRepository,
                         SkillRepository skillRepository) {
        this.experienceRepository = experienceRepository;
        this.educationRepository = educationRepository;
        this.skillRepository = skillRepository;
    }

    // ─── Experience ──────────────────────────────────────────────────────────

    public List<Experience> getAllExperiences() {
        return experienceRepository.findAllByOrderByDisplayOrderAsc();
    }

    public Optional<Experience> getExperienceById(Long id) {
        return experienceRepository.findById(id);
    }

    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }

    // ─── Education ───────────────────────────────────────────────────────────

    public List<Education> getAllEducations() {
        return educationRepository.findAllByOrderByDisplayOrderAsc();
    }

    public Optional<Education> getEducationById(Long id) {
        return educationRepository.findById(id);
    }

    public Education saveEducation(Education education) {
        return educationRepository.save(education);
    }

    public void deleteEducation(Long id) {
        educationRepository.deleteById(id);
    }

    // ─── Skills ──────────────────────────────────────────────────────────────

    public List<Skill> getSkillsByCategory(String category) {
        return skillRepository.findByCategoryOrderByDisplayOrderAsc(category);
    }

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    public Skill saveSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }
}