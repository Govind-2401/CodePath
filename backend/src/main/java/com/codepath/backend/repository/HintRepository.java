package com.codepath.backend.repository;

import com.codepath.backend.entity.Hint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.util.List;

public interface HintRepository extends JpaRepository<Hint, Long> {

    List<Hint> findByProblemIdOrderByHintOrderAsc(Long problemId);

    Optional<Hint> findByProblemIdAndHintOrder(
            Long problemId,
            Integer hintOrder
    );

    boolean existsByProblemIdAndHintOrder(Long problemId, Integer hintOrder);

    boolean existsByProblemIdAndHintOrderAndIdNot(
            Long problemId,
            Integer hintOrder,
            Long id
    );
}
