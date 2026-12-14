package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.SkillRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class SkillFinder {

    private final SkillRepository skillRepository;

    public SkillFinder(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public List<Skill> findByIds(List<Long> skillIds) {
        if (skillIds == null) {
            return new ArrayList<>();
        }

        Set<Long> uniqueIds = new HashSet<>(skillIds);
        List<Skill> skills = new ArrayList<>(skillRepository.findAllById(uniqueIds));

        if (skills.size() != uniqueIds.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "One or more skills were not found");
        }

        return skills;
    }
}
