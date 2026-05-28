package com.example.Portfolio.controller;

import com.example.Portfolio.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Serves the four public-facing pages of the portfolio.
 * All pages use the master.html layout template.
 */
@Controller
public class HomeController {

    private final HomeService homeService;
    private final ProjectService projectService;
    private final ResumeService resumeService;
    private final ContactService contactService;

    public HomeController(HomeService homeService,
                          ProjectService projectService,
                          ResumeService resumeService,
                          ContactService contactService) {
        this.homeService = homeService;
        this.projectService = projectService;
        this.resumeService = resumeService;
        this.contactService = contactService;
    }

    /** Home page — renders hero section + about section */
    @GetMapping({"", "/", "/home"})
    public String showHomePage(Model model) {
        model.addAttribute("title", "Home");
        model.addAttribute("homeContent", homeService.getHomeContent());
        model.addAttribute("contactInfo", contactService.getContactInfo());
        return "master";
    }

    /** Projects page */
    @GetMapping("/projects")
    public String showProjectsPage(Model model) {
        model.addAttribute("title", "Projects");
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("homeContent", homeService.getHomeContent());
        model.addAttribute("contactInfo", contactService.getContactInfo());
        return "master";
    }

    /** Contact page */
    @GetMapping("/contact")
    public String showContactPage(Model model) {
        model.addAttribute("title", "Contact");
        model.addAttribute("contactInfo", contactService.getContactInfo());
        model.addAttribute("homeContent", homeService.getHomeContent());
        return "master";
    }

    /** Resume page */
    @GetMapping("/resume")
    public String showResumePage(Model model) {
        model.addAttribute("title", "Resume");
        model.addAttribute("experiences",  resumeService.getAllExperiences());
        model.addAttribute("educations",   resumeService.getAllEducations());
        model.addAttribute("proSkills",    resumeService.getSkillsByCategory("PROFESSIONAL"));
        model.addAttribute("langSkills",   resumeService.getSkillsByCategory("LANGUAGE"));
        model.addAttribute("homeContent",  homeService.getHomeContent());
        model.addAttribute("contactInfo",  contactService.getContactInfo());
        return "master";
    }
}