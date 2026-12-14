package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import com.devconnect.DevConnect.service.SkillFinder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillFinder skillFinder;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              DeveloperRepository developerRepository,
                              SkillFinder skillFinder) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillFinder = skillFinder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(ProjectResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectResponseDTO getProjectById(Long projectId) {
        return ProjectResponseDTO.from(findProject(projectId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findDistinctBySkillsNameIgnoreCase(skill).stream()
                .map(ProjectResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId) {
        findDeveloper(developerId);

        return projectRepository.findByDeveloperId(developerId).stream()
                .map(ProjectResponseDTO::from)
                .toList();
    }

    @Override
    public ProjectResponseDTO addProject(ProjectRequestDTO request) {
        Project project = new Project();
        copyAllFields(request, project);

        return save(project);
    }

    @Override
    public ProjectResponseDTO replaceProject(Long projectId, ProjectRequestDTO request) {
        Project project = findProject(projectId);
        copyAllFields(request, project);

        return save(project);
    }

    @Override
    public ProjectResponseDTO updateProject(Long projectId, PatchProjectRequestDTO request) {
        Project project = findProject(projectId);

        if (request.title() != null) {
            project.setTitle(request.title());
        }
        if (request.description() != null) {
            project.setDescription(request.description());
        }
        if (request.status() != null) {
            project.setStatus(request.status());
        }
        if (request.ownerId() != null) {
            project.setOwner(findDeveloper(request.ownerId()));
        }
        if (request.skillIds() != null) {
            project.setSkills(skillFinder.findByIds(request.skillIds()));
        }

        return save(project);
    }

    private Project findProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    }

    private Developer findDeveloper(Long developerId) {
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }

    private void copyAllFields(ProjectRequestDTO request, Project project) {
        project.setTitle(request.title());
        project.setDescription(request.description());
        project.setStatus(request.status());
        project.setOwner(findDeveloper(request.ownerId()));
        project.setSkills(skillFinder.findByIds(request.skillIds()));
    }

    private ProjectResponseDTO save(Project project) {
        project.setUpdatedAt(LocalDateTime.now());
        return ProjectResponseDTO.from(projectRepository.saveAndFlush(project));
    }
}
