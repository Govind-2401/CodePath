package com.codepath.backend.seeder;

import com.codepath.backend.entity.Note;
import com.codepath.backend.entity.Topic;
import com.codepath.backend.repository.NoteRepository;
import com.codepath.backend.repository.TopicRepository;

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

@Order(4)
@Component
public class TopicLessonDataSeeder implements CommandLineRunner {

    private final TopicRepository topicRepository;
    private final NoteRepository noteRepository;
    private final ObjectMapper objectMapper;

    public TopicLessonDataSeeder(
            TopicRepository topicRepository,
            NoteRepository noteRepository,
            ObjectMapper objectMapper) {

        this.topicRepository = topicRepository;
        this.noteRepository = noteRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        ClassPathResource resource =
                new ClassPathResource("data/topic-lessons.json");

        try (InputStream inputStream = resource.getInputStream()) {

            List<Map<String, String>> lessons = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Map<String, String>>>() {}
            );

            int insertedCount = 0;
            int updatedCount = 0;
            int skippedCount = 0;

            for (Map<String, String> lessonData : lessons) {

                String topicName = lessonData.get("topicName");
                String title = lessonData.get("title");
                String content = lessonData.get("content");

                if (topicName == null || title == null || content == null
                        || topicName.isBlank()
                        || title.isBlank()
                        || content.isBlank()) {

                    skippedCount++;
                    continue;
                }

                var topicOptional =
                        topicRepository.findByNameIgnoreCase(topicName);

                if (topicOptional.isEmpty()) {
                    System.out.println("Topic not found: " + topicName);
                    skippedCount++;
                    continue;
                }

                Topic topic = topicOptional.get();

                Optional<Note> existingNote =
                        noteRepository
                                .findByTopicIdAndProblemIsNullAndTitleIgnoreCase(
                                        topic.getId(),
                                        title
                                );

                Note note;

                if (existingNote.isPresent()) {

                    note = existingNote.get();
                    note.setContent(content);

                    noteRepository.save(note);
                    updatedCount++;

                } else {

                    note = new Note();
                    note.setTitle(title);
                    note.setContent(content);
                    note.setTopic(topic);
                    note.setProblem(null);

                    noteRepository.save(note);
                    insertedCount++;
                }
            }

            System.out.println(
                    "CodePath Topic Lesson Seeder: "
                            + insertedCount + " lessons inserted, "
                            + updatedCount + " lessons updated, "
                            + skippedCount + " lessons skipped."
            );
        }
    }
}
