package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;

import java.util.List;

public interface ProjectService {

    List<ProjectResponseDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Long projectId);

    List<ProjectResponseDTO> getProjectsBySkill(String skill);

    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);

    ProjectResponseDTO addProject(ProjectRequestDTO request);

    ProjectResponseDTO replaceProject(Long projectId, ProjectRequestDTO request);

    ProjectResponseDTO updateProject(Long projectId, PatchProjectRequestDTO request);
}
