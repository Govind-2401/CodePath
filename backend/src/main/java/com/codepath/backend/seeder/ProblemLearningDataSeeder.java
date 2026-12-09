package com.codepath.backend.seeder;

import com.codepath.backend.entity.*;
import com.codepath.backend.repository.*;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Order(5)
@Component
public class ProblemLearningDataSeeder implements CommandLineRunner {

    private final ProblemRepository problemRepository;
    private final TopicRepository topicRepository;
    private final NoteRepository noteRepository;
    private final HintRepository hintRepository;
    private final PseudocodeRepository pseudocodeRepository;
    private final LearningResourceRepository resourceRepository;
    private final ObjectMapper objectMapper;

    public ProblemLearningDataSeeder(
            ProblemRepository problemRepository,
            TopicRepository topicRepository,
            NoteRepository noteRepository,
            HintRepository hintRepository,
            PseudocodeRepository pseudocodeRepository,
            LearningResourceRepository resourceRepository,
            ObjectMapper objectMapper) {

        this.problemRepository = problemRepository;
        this.topicRepository = topicRepository;
        this.noteRepository = noteRepository;
        this.hintRepository = hintRepository;
        this.pseudocodeRepository = pseudocodeRepository;
        this.resourceRepository = resourceRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        ClassPathResource resource =
                new ClassPathResource("data/problem-learning-content.json");

        try (InputStream inputStream = resource.getInputStream()) {

            List<Map<String, Object>> problems = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Map<String, Object>>>() {}
            );

            int notesInserted = 0;
            int notesUpdated = 0;
            int notesSkipped = 0;

            int hintsInserted = 0;
            int hintsUpdated = 0;
            int hintsSkipped = 0;

            int pseudocodeInserted = 0;
            int pseudocodeUpdated = 0;
            int pseudocodeSkipped = 0;

            int resourcesInserted = 0;
            int resourcesUpdated = 0;
            int resourcesSkipped = 0;

            for (Map<String, Object> problemData : problems) {

                Object problemNumberValue = problemData.get("problemNumber");

                if (!(problemNumberValue instanceof Number)) {
                    System.out.println("Invalid problem number. Skipping entry.");
                    continue;
                }

                Integer problemNumber =
                        ((Number) problemNumberValue).intValue();

                Optional<Problem> problemOptional =
                        problemRepository.findByProblemNumber(problemNumber);

                if (problemOptional.isEmpty()) {
                    System.out.println(
                            "Problem not found: " + problemNumber
                    );
                    continue;
                }

                Problem problem = problemOptional.get();

                // =========================
                // NOTES
                // =========================

                List<?> notes =
                        getList(problemData.get("notes"));

                for (Object item : notes) {

                    Map<?, ?> noteData = getMap(item);

                    String topicName = getString(noteData, "topicName");
                    String title = getString(noteData, "title");
                    String content = getString(noteData, "content");

                    if (isBlank(topicName) || isBlank(title)
                            || isBlank(content)) {

                        notesSkipped++;
                        continue;
                    }

                    Optional<Topic> topicOptional =
                            topicRepository.findByNameIgnoreCase(topicName);

                    if (topicOptional.isEmpty()) {
                        System.out.println(
                                "Topic not found: " + topicName
                        );
                        notesSkipped++;
                        continue;
                    }

                    Topic topic = topicOptional.get();

                    Optional<Note> existingNote =
                            noteRepository
                                    .findByProblemIdAndTopicIdAndTitleIgnoreCase(
                                            problem.getId(),
                                            topic.getId(),
                                            title
                                    );

                    Note note;

                    if (existingNote.isPresent()) {

                        note = existingNote.get();
                        note.setContent(content);

                        noteRepository.save(note);
                        notesUpdated++;

                    } else {

                        note = new Note();
                        note.setTitle(title);
                        note.setContent(content);
                        note.setProblem(problem);
                        note.setTopic(topic);

                        noteRepository.save(note);
                        notesInserted++;
                    }
                }

                // =========================
                // HINTS
                // =========================

                List<?> hints =
                        getList(problemData.get("hints"));

                for (Object item : hints) {

                    Map<?, ?> hintData = getMap(item);

                    Integer hintOrder =
                            getInteger(hintData.get("hintOrder"));

                    String content =
                            getString(hintData, "content");

                    if (hintOrder == null || isBlank(content)) {
                        hintsSkipped++;
                        continue;
                    }

                    Optional<Hint> existingHint =
                            hintRepository.findByProblemIdAndHintOrder(
                                    problem.getId(),
                                    hintOrder
                            );

                    Hint hint;

                    if (existingHint.isPresent()) {

                        hint = existingHint.get();
                        hint.setContent(content);

                        hintRepository.save(hint);
                        hintsUpdated++;

                    } else {

                        hint = new Hint();
                        hint.setContent(content);
                        hint.setHintOrder(hintOrder);
                        hint.setProblem(problem);

                        hintRepository.save(hint);
                        hintsInserted++;
                    }
                }

                // =========================
                // PSEUDOCODE
                // =========================

                Object pseudocodeObject =
                        problemData.get("pseudocode");

                if (pseudocodeObject instanceof Map<?, ?> pseudocodeData) {

                    String content =
                            getString(pseudocodeData, "content");

                    if (isBlank(content)) {

                        pseudocodeSkipped++;

                    } else {

                        Optional<Pseudocode> existingPseudocode =
                                pseudocodeRepository.findByProblemId(
                                        problem.getId()
                                );

                        Pseudocode pseudocode;

                        if (existingPseudocode.isPresent()) {

                            pseudocode = existingPseudocode.get();
                            pseudocode.setContent(content);

                            pseudocodeRepository.save(pseudocode);
                            pseudocodeUpdated++;

                        } else {

                            pseudocode = new Pseudocode();
                            pseudocode.setContent(content);
                            pseudocode.setProblem(problem);

                            pseudocodeRepository.save(pseudocode);
                            pseudocodeInserted++;
                        }
                    }

                } else if (pseudocodeObject != null) {

                    pseudocodeSkipped++;
                }

                // =========================
                // LEARNING RESOURCES
                // =========================

                List<?> resources =
                        getList(problemData.get("resources"));

                for (Object item : resources) {

                    Map<?, ?> resourceData = getMap(item);

                    String title =
                            getString(resourceData, "title");

                    String url =
                            getString(resourceData, "url");

                    String resourceTypeName =
                            getString(resourceData, "resourceType");

                    if (isBlank(title) || isBlank(url)
                            || isBlank(resourceTypeName)) {

                        resourcesSkipped++;
                        continue;
                    }

                    ResourceType resourceType;

                    try {
                        resourceType = ResourceType.valueOf(
                                resourceTypeName.trim().toUpperCase()
                        );
                    } catch (IllegalArgumentException exception) {
                        System.out.println(
                                "Invalid resource type: " + resourceTypeName
                        );
                        resourcesSkipped++;
                        continue;
                    }

                    Optional<LearningResource> existingResource =
                            resourceRepository.findByProblemIdAndUrl(
                                    problem.getId(),
                                    url
                            );

                    LearningResource learningResource;

                    if (existingResource.isPresent()) {

                        learningResource = existingResource.get();
                        learningResource.setTitle(title);
                        learningResource.setResourceType(resourceType);

                        resourceRepository.save(learningResource);
                        resourcesUpdated++;

                    } else {

                        learningResource = new LearningResource();
                        learningResource.setTitle(title);
                        learningResource.setUrl(url);
                        learningResource.setResourceType(resourceType);
                        learningResource.setProblem(problem);

                        resourceRepository.save(learningResource);
                        resourcesInserted++;
                    }
                }
            }

            // =========================
            // SEEDER SUMMARY
            // =========================

            System.out.println("\n========== CODEPATH PROBLEM LEARNING SEEDER ==========");

            System.out.println(
                    "Notes: " + notesInserted + " inserted, "
                            + notesUpdated + " updated, "
                            + notesSkipped + " skipped."
            );

            System.out.println(
                    "Hints: " + hintsInserted + " inserted, "
                            + hintsUpdated + " updated, "
                            + hintsSkipped + " skipped."
            );

            System.out.println(
                    "Pseudocode: " + pseudocodeInserted + " inserted, "
                            + pseudocodeUpdated + " updated, "
                            + pseudocodeSkipped + " skipped."
            );

            System.out.println(
                    "Resources: " + resourcesInserted + " inserted, "
                            + resourcesUpdated + " updated, "
                            + resourcesSkipped + " skipped."
            );

            System.out.println("======================================================\n");
        }
    }

    private List<?> getList(Object value) {
        return value instanceof List<?> list ? list : List.of();
    }

    private Map<?, ?> getMap(Object value) {
        return value instanceof Map<?, ?> map ? map : Map.of();
    }

    private String getString(Map<?, ?> data, String key) {
        Object value = data.get(key);
        return value instanceof String string ? string : null;
    }

    private Integer getInteger(Object value) {
        return value instanceof Number number
                ? number.intValue()
                : null;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}