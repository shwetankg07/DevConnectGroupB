package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PatchDeveloperRequestDTO(
        @Size(min = 2, max = 100) String name,
        @Email @Size(min = 3) String email,
        @Size(min = 1, max = 20) String phoneNumber,
        @Size(min = 1, max = 2000) String bio,
        @Size(max = 100) String city,
        @Min(0) @Max(60) Double yearsOfExperience,
        @Size(max = 255) String githubUrl,
        @Size(max = 255) String linkedinUrl,
        List<@NotNull Long> skillIds
) {
}
