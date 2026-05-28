package com.example.Portfolio.controller;

import com.example.Portfolio.model.*;
import com.example.Portfolio.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

/**
 * Admin panel controller — handles all CRUD operations for portfolio content.
 * Access at /admin
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final HomeService homeService;
    private final ProjectService projectService;
    private final ResumeService resumeService;
    private final ContactService contactService;
    private final FileUploadService fileUploadService;

    public AdminController(HomeService homeService,
                           ProjectService projectService,
                           ResumeService resumeService,
                           ContactService contactService,
                           FileUploadService fileUploadService) {
        this.homeService = homeService;
        this.projectService = projectService;
        this.resumeService = resumeService;
        this.contactService = contactService;
        this.fileUploadService = fileUploadService;
    }

    // ─── Admin Panel GET ──────────────────────────────────────────────────────

    @GetMapping({"", "/"})
    public String showAdminPanel(Model model) {
        model.addAttribute("homeContent",  homeService.getHomeContent());
        model.addAttribute("contactInfo",  contactService.getContactInfo());
        model.addAttribute("projects",     projectService.getAllProjects());
        model.addAttribute("experiences",  resumeService.getAllExperiences());
        model.addAttribute("educations",   resumeService.getAllEducations());
        model.addAttribute("allSkills",    resumeService.getAllSkills());
        return "admin/panel";
    }

    // ─── Home Content ─────────────────────────────────────────────────────────

    @PostMapping("/home")
    public String saveHomeContent(@ModelAttribute HomeContent homeContent,
                                  @RequestParam(value = "profileImageFile", required = false) MultipartFile profileImageFile,
                                  RedirectAttributes redirectAttributes) {
        try {
            HomeContent existing = homeService.getHomeContent();
            // Preserve the existing ID so we update instead of insert
            homeContent.setId(existing.getId());

            // Handle profile image upload
            if (profileImageFile != null && !profileImageFile.isEmpty()) {
                // Delete old image if present
                if (existing.getProfileImage() != null) {
                    fileUploadService.deleteFile(existing.getProfileImage());
                }
                String filename = fileUploadService.saveFile(profileImageFile);
                homeContent.setProfileImage(filename);
            } else {
                // Keep existing image
                homeContent.setProfileImage(existing.getProfileImage());
            }

            homeService.save(homeContent);
            redirectAttributes.addFlashAttribute("successMessage", "Home content updated successfully.");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "File upload failed: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    // ─── Projects ─────────────────────────────────────────────────────────────

    @PostMapping("/projects/add")
    public String addProject(@ModelAttribute Project project,
                             @RequestParam(value = "thumbnailFile", required = false) MultipartFile thumbnailFile,
                             RedirectAttributes redirectAttributes) {
        try {
            if (thumbnailFile != null && !thumbnailFile.isEmpty()) {
                String filename = fileUploadService.saveFile(thumbnailFile);
                project.setThumbnailImage(filename);
            }
            projectService.save(project);
            redirectAttributes.addFlashAttribute("successMessage", "Project added successfully.");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "File upload failed: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @PostMapping("/projects/delete/{id}")
    public String deleteProject(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        projectService.getById(id).ifPresent(p -> {
            if (p.getThumbnailImage() != null) {
                fileUploadService.deleteFile(p.getThumbnailImage());
            }
            projectService.delete(id);
        });
        redirectAttributes.addFlashAttribute("successMessage", "Project deleted.");
        return "redirect:/admin";
    }

    // ─── Experience ───────────────────────────────────────────────────────────

    @PostMapping("/experience/add")
    public String addExperience(@ModelAttribute Experience experience,
                                RedirectAttributes redirectAttributes) {
        resumeService.saveExperience(experience);
        redirectAttributes.addFlashAttribute("successMessage", "Experience entry added.");
        return "redirect:/admin";
    }

    @PostMapping("/experience/delete/{id}")
    public String deleteExperience(@PathVariable Long id,
                                   RedirectAttributes redirectAttributes) {
        resumeService.deleteExperience(id);
        redirectAttributes.addFlashAttribute("successMessage", "Experience entry deleted.");
        return "redirect:/admin";
    }

    // ─── Education ────────────────────────────────────────────────────────────

    @PostMapping("/education/add")
    public String addEducation(@ModelAttribute Education education,
                               RedirectAttributes redirectAttributes) {
        resumeService.saveEducation(education);
        redirectAttributes.addFlashAttribute("successMessage", "Education entry added.");
        return "redirect:/admin";
    }

    @PostMapping("/education/delete/{id}")
    public String deleteEducation(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        resumeService.deleteEducation(id);
        redirectAttributes.addFlashAttribute("successMessage", "Education entry deleted.");
        return "redirect:/admin";
    }

    // ─── Skills ───────────────────────────────────────────────────────────────

    @PostMapping("/skills/add")
    public String addSkill(@ModelAttribute Skill skill,
                           RedirectAttributes redirectAttributes) {
        resumeService.saveSkill(skill);
        redirectAttributes.addFlashAttribute("successMessage", "Skill added.");
        return "redirect:/admin";
    }

    @PostMapping("/skills/delete/{id}")
    public String deleteSkill(@PathVariable Long id,
                              RedirectAttributes redirectAttributes) {
        resumeService.deleteSkill(id);
        redirectAttributes.addFlashAttribute("successMessage", "Skill deleted.");
        return "redirect:/admin";
    }

    // ─── Contact ──────────────────────────────────────────────────────────────

    @PostMapping("/contact")
    public String saveContact(@ModelAttribute ContactInfo contactInfo,
                              RedirectAttributes redirectAttributes) {
        // Preserve ID
        ContactInfo existing = contactService.getContactInfo();
        contactInfo.setId(existing.getId());
        contactService.save(contactInfo);
        redirectAttributes.addFlashAttribute("successMessage", "Contact info updated.");
        return "redirect:/admin";
    }
}