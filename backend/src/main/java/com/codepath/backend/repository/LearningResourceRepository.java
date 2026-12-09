package com.codepath.backend.repository;

import com.codepath.backend.entity.LearningResource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.util.List;

public interface LearningResourceRepository
        extends JpaRepository<LearningResource, Long> {

    List<LearningResource> findByProblemId(Long problemId);

    Optional<LearningResource> findByProblemIdAndUrl(
            Long problemId,
            String url
    );
}