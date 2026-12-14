package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.DeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import com.devconnect.DevConnect.service.SkillFinder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillFinder skillFinder;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillFinder skillFinder) {
        this.developerRepository = developerRepository;
        this.skillFinder = skillFinder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        return DeveloperResponseDTO.from(findDeveloper(developerId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDistinctBySkillsNameIgnoreCase(skill).stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    public DeveloperResponseDTO addDeveloper(DeveloperRequestDTO request) {
        checkDuplicates(null, request.email(), request.phoneNumber(), request.githubUrl(), request.linkedinUrl());

        Developer developer = new Developer();
        copyAllFields(request, developer);

        return save(developer);
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long developerId, DeveloperRequestDTO request) {
        Developer developer = findDeveloper(developerId);
        checkDuplicates(developerId, request.email(), request.phoneNumber(), request.githubUrl(), request.linkedinUrl());

        copyAllFields(request, developer);

        return save(developer);
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO request) {
        Developer developer = findDeveloper(developerId);
        checkDuplicates(developerId, request.email(), request.phoneNumber(), request.githubUrl(), request.linkedinUrl());

        if (request.name() != null) {
            developer.setName(request.name());
        }
        if (request.email() != null) {
            developer.setEmail(request.email());
        }
        if (request.phoneNumber() != null) {
            developer.setPhoneNumber(request.phoneNumber());
        }
        if (request.bio() != null) {
            developer.setBio(request.bio());
        }
        if (request.city() != null) {
            developer.setCity(request.city());
        }
        if (request.yearsOfExperience() != null) {
            developer.setYearsOfExperience(request.yearsOfExperience());
        }
        if (request.githubUrl() != null) {
            developer.setGithubUrl(request.githubUrl());
        }
        if (request.linkedinUrl() != null) {
            developer.setLinkedinUrl(request.linkedinUrl());
        }
        if (request.skillIds() != null) {
            developer.setSkills(skillFinder.findByIds(request.skillIds()));
        }

        return save(developer);
    }

    private Developer findDeveloper(Long developerId) {
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }

    private void copyAllFields(DeveloperRequestDTO request, Developer developer) {
        developer.setName(request.name());
        developer.setEmail(request.email());
        developer.setPhoneNumber(request.phoneNumber());
        developer.setBio(request.bio());
        developer.setCity(request.city());
        developer.setYearsOfExperience(request.yearsOfExperience());
        developer.setGithubUrl(request.githubUrl());
        developer.setLinkedinUrl(request.linkedinUrl());
        developer.setSkills(skillFinder.findByIds(request.skillIds()));
    }

    private void checkDuplicates(Long developerId, String email, String phoneNumber,
                                 String githubUrl, String linkedinUrl) {
        if (email != null) {
            checkNotTaken(developerRepository.findByEmail(email), developerId, "Email");
        }
        if (phoneNumber != null) {
            checkNotTaken(developerRepository.findByPhoneNumber(phoneNumber), developerId, "Phone number");
        }
        if (githubUrl != null) {
            checkNotTaken(developerRepository.findByGithubUrl(githubUrl), developerId, "GitHub URL");
        }
        if (linkedinUrl != null) {
            checkNotTaken(developerRepository.findByLinkedinUrl(linkedinUrl), developerId, "LinkedIn URL");
        }
    }

    private void checkNotTaken(Optional<Developer> match, Long developerId, String field) {
        if (match.isPresent() && !match.get().getDeveloperId().equals(developerId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, field + " is already in use");
        }
    }

    private DeveloperResponseDTO save(Developer developer) {
        developer.setUpdatedAt(LocalDateTime.now());
        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(developer));
    }
}
