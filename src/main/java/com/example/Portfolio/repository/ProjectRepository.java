package com.example.Portfolio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Portfolio.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    /** Returns all projects sorted by display_order ascending */
    List<Project> findAllByOrderByDisplayOrderAsc();
}
