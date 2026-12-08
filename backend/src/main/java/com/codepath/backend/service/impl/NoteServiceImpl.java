package com.codepath.backend.service.impl;

import com.codepath.backend.dto.NoteRequest;
import com.codepath.backend.dto.NoteResponse;
import com.codepath.backend.entity.Note;
import com.codepath.backend.entity.Problem;
import com.codepath.backend.entity.Topic;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.NoteRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.TopicRepository;
import com.codepath.backend.service.NoteService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final TopicRepository topicRepository;
    private final ProblemRepository problemRepository;

    public NoteServiceImpl(
            NoteRepository noteRepository,
            TopicRepository topicRepository,
            ProblemRepository problemRepository) {

        this.noteRepository = noteRepository;
        this.topicRepository = topicRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public NoteResponse createNote(NoteRequest request) {

        Topic topic = topicRepository.findById(request.getTopicId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with ID: " + request.getTopicId()));

        Problem problem = getOptionalProblem(request.getProblemId());

        validateProblemTopic(problem, topic);

        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setTopic(topic);
        note.setProblem(problem);

        Note savedNote = noteRepository.save(note);

        return mapToResponse(savedNote);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NoteResponse> getAllNotes() {

        return noteRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public NoteResponse getNoteById(Long id) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Note not found with ID: " + id));

        return mapToResponse(note);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NoteResponse> getNotesByTopic(Long topicId) {

        if (!topicRepository.existsById(topicId)) {
            throw new ResourceNotFoundException(
                    "Topic not found with ID: " + topicId);
        }

        // Only generic topic notes
        return noteRepository.findByTopicIdAndProblemIsNull(topicId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NoteResponse> getNotesByProblem(Long problemId) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Problem not found with ID: " + problemId));

        // LinkedHashMap prevents duplicate notes while preserving order
        Map<Long, Note> notesMap = new LinkedHashMap<>();

        // Fetch generic notes for all topics associated with this problem
        for (Topic topic : problem.getTopics()) {

            List<Note> topicNotes =
                    noteRepository.findByTopicIdAndProblemIsNull(topic.getId());

            for (Note note : topicNotes) {
                notesMap.put(note.getId(), note);
            }
        }

        // Fetch notes specifically created for this problem
        List<Note> problemNotes = noteRepository.findByProblemId(problemId);

        for (Note note : problemNotes) {
            notesMap.put(note.getId(), note);
        }

        return notesMap.values()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public NoteResponse updateNote(Long id, NoteRequest request) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Note not found with ID: " + id));

        Topic topic = topicRepository.findById(request.getTopicId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with ID: " + request.getTopicId()));

        Problem problem = getOptionalProblem(request.getProblemId());

        validateProblemTopic(problem, topic);

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setTopic(topic);
        note.setProblem(problem);

        Note updatedNote = noteRepository.save(note);

        return mapToResponse(updatedNote);
    }

    @Override
    public void deleteNote(Long id) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Note not found with ID: " + id));

        noteRepository.delete(note);
    }

    private Problem getOptionalProblem(Long problemId) {

        if (problemId == null) {
            return null;
        }

        return problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Problem not found with ID: " + problemId));
    }

    private void validateProblemTopic(Problem problem, Topic topic) {

        if (problem == null) {
            return;
        }

        boolean topicAssociated = problem.getTopics()
                .stream()
                .anyMatch(existingTopic ->
                        existingTopic.getId().equals(topic.getId()));

        if (!topicAssociated) {
            throw new IllegalArgumentException(
                    "The selected topic is not associated with this problem.");
        }
    }

    private NoteResponse mapToResponse(Note note) {

        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getTopic().getId(),
                note.getTopic().getName(),
                note.getProblem() != null ? note.getProblem().getId() : null,
                note.getCreatedAt()
        );
    }
}