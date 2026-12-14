package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;

import java.time.LocalDateTime;
import java.util.List;

public record DeveloperResponseDTO(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String bio,
        String city,
        Double yearsOfExperience,
        String githubUrl,
        String linkedinUrl,
        List<String> skills,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static DeveloperResponseDTO from(Developer developer) {
        List<String> skillNames = developer.getSkills().stream()
                .map(Skill::getName)
                .sorted()
                .toList();

        return new DeveloperResponseDTO(
                developer.getDeveloperId(),
                developer.getName(),
                developer.getEmail(),
                developer.getPhoneNumber(),
                developer.getBio(),
                developer.getCity(),
                developer.getYearsOfExperience(),
                developer.getGithubUrl(),
                developer.getLinkedinUrl(),
                skillNames,
                developer.getCreatedAt(),
                developer.getUpdatedAt()
        );
    }
}
