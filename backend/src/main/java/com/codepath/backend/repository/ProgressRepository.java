package com.codepath.backend.repository;

import com.codepath.backend.entity.Progress;
import com.codepath.backend.entity.ProgressStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProgressRepository extends JpaRepository<Progress, Long> {

    List<Progress> findByUserId(Long userId);

    Optional<Progress> findByUserIdAndProblemId(Long userId, Long problemId);

    List<Progress> findByUserIdAndStatus(Long userId, ProgressStatus status);

    long countByUserIdAndStatus(Long userId, ProgressStatus status);
}