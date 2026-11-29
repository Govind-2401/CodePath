package com.codepath.backend.repository;

import com.codepath.backend.entity.Pseudocode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PseudocodeRepository extends JpaRepository<Pseudocode, Long> {

    Optional<Pseudocode> findByProblemId(Long problemId);

    boolean existsByProblemId(Long problemId);
}