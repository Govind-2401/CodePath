package com.codepath.backend.repository;

import java.util.Optional;
import com.codepath.backend.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    // Fetch generic notes belonging to a topic
    List<Note> findByTopicIdAndProblemIsNull(Long topicId);

    // Fetch notes belonging to a specific problem and topic
    List<Note> findByTopicIdAndProblemId(Long topicId, Long problemId);

    // Fetch all notes belonging to a specific problem
    List<Note> findByProblemId(Long problemId);

    // Prevent duplicate topic-level lessons
    boolean existsByTopicIdAndProblemIsNullAndTitleIgnoreCase(
            Long topicId,
            String title
    );

    Optional<Note> findByTopicIdAndProblemIsNullAndTitleIgnoreCase(
            Long topicId,
            String title
    );

    Optional<Note> findByProblemIdAndTopicIdAndTitleIgnoreCase(
            Long problemId,
            Long topicId,
            String title
    );
}