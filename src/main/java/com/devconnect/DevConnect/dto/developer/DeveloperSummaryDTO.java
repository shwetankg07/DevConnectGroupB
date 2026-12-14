package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;

public record DeveloperSummaryDTO(Long id, String name) {

    public static DeveloperSummaryDTO from(Developer developer) {
        return new DeveloperSummaryDTO(developer.getDeveloperId(), developer.getName());
    }
}
