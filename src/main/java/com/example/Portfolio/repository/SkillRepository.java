package com.example.Portfolio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Portfolio.model.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long>{

     /** Fetch skills filtered by category (PROFESSIONAL or LANGUAGE) */
    List<Skill> findByCategoryOrderByDisplayOrderAsc(String category);
}
