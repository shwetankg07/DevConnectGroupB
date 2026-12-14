package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.ProjectStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PatchProjectRequestDTO(
        @Size(min = 1, max = 255) String title,
        @Size(min = 1, max = 2000) String description,
        ProjectStatus status,
        Long ownerId,
        List<@NotNull Long> skillIds
) {
}
