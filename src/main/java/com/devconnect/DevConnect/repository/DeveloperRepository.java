package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    Optional<Developer> findByEmail(String email);

    Optional<Developer> findByPhoneNumber(String phoneNumber);

    Optional<Developer> findByGithubUrl(String githubUrl);

    Optional<Developer> findByLinkedinUrl(String linkedinUrl);

    List<Developer> findDistinctBySkillsNameIgnoreCase(String skillName);
}
