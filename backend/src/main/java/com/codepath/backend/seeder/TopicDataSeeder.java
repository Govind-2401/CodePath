package com.codepath.backend.seeder;

import com.codepath.backend.entity.Topic;
import com.codepath.backend.repository.TopicRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import org.springframework.core.annotation.Order;

import java.util.List;

@Order(2)
@Component
public class TopicDataSeeder implements CommandLineRunner {

    private final TopicRepository topicRepository;

    public TopicDataSeeder(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    @Override
    public void run(String... args) {

        List<Topic> topics = List.of(
                createTopic("Arrays",
                        "Learn how to store and access elements using indexed collections."),

                createTopic("Strings",
                        "Learn string manipulation, character operations and pattern-based problems."),

                createTopic("Hashing",
                        "Learn hash maps and hash sets for efficient searching and frequency counting."),

                createTopic("Two Pointers",
                        "Learn techniques that use two indexes to solve array and string problems."),

                createTopic("Sliding Window",
                        "Learn how to solve subarray and substring problems using a moving window."),

                createTopic("Binary Search",
                        "Learn efficient searching techniques using sorted data."),

                createTopic("Recursion",
                        "Learn how a function solves a problem by calling itself on smaller inputs."),

                createTopic("Backtracking",
                        "Learn to explore possible solutions and undo choices when necessary."),

                createTopic("Linked List",
                        "Learn how nodes connect to form linear data structures."),

                createTopic("Stack",
                        "Learn the last-in-first-out data structure and its applications."),

                createTopic("Queue",
                        "Learn the first-in-first-out data structure and its applications."),

                createTopic("Trees",
                        "Learn hierarchical data structures and their traversal techniques."),

                createTopic("Binary Search Tree",
                        "Learn binary trees that maintain an ordered arrangement of values."),

                createTopic("Heap",
                        "Learn priority-based data structures and efficient minimum or maximum retrieval."),

                createTopic("Graphs",
                        "Learn how to represent and explore relationships between connected nodes."),

                createTopic("Greedy",
                        "Learn approaches that make locally optimal choices to solve problems."),

                createTopic("Dynamic Programming",
                        "Learn to solve complex problems by combining results of smaller subproblems."),

                createTopic("Bit Manipulation",
                        "Learn to perform operations directly on binary representations of numbers."),

                createTopic("Trie",
                        "Learn tree-based structures used for efficient prefix and word searching."),

                createTopic("Intervals",
                        "Learn techniques for handling overlapping and non-overlapping ranges."),

                createTopic("Math",
                        "Learn mathematical concepts and techniques used in problem solving."),

                createTopic("Sorting",
                        "Learn techniques for arranging data in ascending or descending order."),

                createTopic("Design",
                        "Learn how to design data structures and systems to meet specific requirements.")
        );

        int insertedCount = 0;

        for (Topic topic : topics) {

            if (!topicRepository.existsByNameIgnoreCase(topic.getName())) {
                topicRepository.save(topic);
                insertedCount++;
            }
        }

        System.out.println(
                "CodePath Topic Seeder: " + insertedCount
                        + " topics inserted successfully."
        );
    }

    private Topic createTopic(String name, String description) {

        Topic topic = new Topic();
        topic.setName(name);
        topic.setDescription(description);

        return topic;
    }
}