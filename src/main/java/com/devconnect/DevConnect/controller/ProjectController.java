package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<ProjectResponseDTO> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ProjectResponseDTO getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @GetMapping("/search")
    public List<ProjectResponseDTO> getProjectsBySkill(@RequestParam String skill) {
        return projectService.getProjectsBySkill(skill);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectResponseDTO addProject(@Valid @RequestBody ProjectRequestDTO request) {
        return projectService.addProject(request);
    }

    @PutMapping("/{id}")
    public ProjectResponseDTO replaceProject(@PathVariable Long id,
                                             @Valid @RequestBody ProjectRequestDTO request) {
        return projectService.replaceProject(id, request);
    }

    @PatchMapping("/{id}")
    public ProjectResponseDTO updateProject(@PathVariable Long id,
                                            @Valid @RequestBody PatchProjectRequestDTO request) {
        return projectService.updateProject(id, request);
    }
}
