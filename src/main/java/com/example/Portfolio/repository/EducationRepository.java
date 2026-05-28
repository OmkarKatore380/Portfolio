package com.example.Portfolio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Portfolio.model.Education;

public interface EducationRepository extends JpaRepository<Education, Long>{

    List<Education> findAllByOrderByDisplayOrderAsc();

}
