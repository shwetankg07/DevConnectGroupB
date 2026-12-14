package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.DeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;

import java.util.List;

public interface DeveloperService {

    List<DeveloperResponseDTO> getAllDevelopers();

    DeveloperResponseDTO getDeveloperById(Long developerId);

    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    DeveloperResponseDTO addDeveloper(DeveloperRequestDTO request);

    DeveloperResponseDTO replaceDeveloper(Long developerId, DeveloperRequestDTO request);

    DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO request);
}
