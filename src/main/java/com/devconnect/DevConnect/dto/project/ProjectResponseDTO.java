package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.dto.developer.DeveloperSummaryDTO;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectStatus;
import com.devconnect.DevConnect.model.Skill;

import java.time.LocalDateTime;
import java.util.List;

public record ProjectResponseDTO(
        Long id,
        String title,
        String description,
        ProjectStatus status,
        DeveloperSummaryDTO owner,
        List<String> skills,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static ProjectResponseDTO from(Project project) {
        List<String> skillNames = project.getSkills().stream()
                .map(Skill::getName)
                .sorted()
                .toList();

        return new ProjectResponseDTO(
                project.getProjectId(),
                project.getTitle(),
                project.getDescription(),
                project.getStatus(),
                DeveloperSummaryDTO.from(project.getOwner()),
                skillNames,
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
