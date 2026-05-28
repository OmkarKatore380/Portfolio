package com.example.Portfolio.service;

import com.example.Portfolio.model.Project;
import com.example.Portfolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic for portfolio projects.
 */
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    /** Returns all projects ordered by displayOrder */
    public List<Project> getAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAsc();
    }

    /** Finds a project by ID, returns empty Optional if not found */
    public Optional<Project> getById(Long id) {
        return projectRepository.findById(id);
    }

    /** Saves (create or update) a project */
    public Project save(Project project) {
        return projectRepository.save(project);
    }

    /** Deletes a project by ID */
    public void delete(Long id) {
        projectRepository.deleteById(id);
    }

    /** Check if a project with given ID exists */
    public boolean exists(Long id) {
        return projectRepository.existsById(id);
    }
}