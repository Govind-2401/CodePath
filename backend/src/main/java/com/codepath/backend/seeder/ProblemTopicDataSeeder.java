package com.codepath.backend.seeder;

import com.codepath.backend.entity.Problem;
import com.codepath.backend.entity.Topic;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.TopicRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.core.annotation.Order;

import java.util.List;
import java.util.Map;

@Order(3)
@Component
public class ProblemTopicDataSeeder implements CommandLineRunner {

    private final ProblemRepository problemRepository;
    private final TopicRepository topicRepository;

    public ProblemTopicDataSeeder(
            ProblemRepository problemRepository,
            TopicRepository topicRepository) {

        this.problemRepository = problemRepository;
        this.topicRepository = topicRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        Map<Integer, List<String>> mappings = Map.ofEntries(

                // EASY
                Map.entry(1, List.of("Arrays", "Hashing", "Two Pointers")),
                Map.entry(9, List.of("Math", "Strings")),
                Map.entry(20, List.of("Strings", "Stack")),
                Map.entry(121, List.of("Arrays", "Greedy")),
                Map.entry(26, List.of("Arrays", "Two Pointers")),
                Map.entry(27, List.of("Arrays", "Two Pointers")),
                Map.entry(35, List.of("Arrays", "Binary Search")),
                Map.entry(58, List.of("Strings")),
                Map.entry(66, List.of("Arrays", "Math")),
                Map.entry(67, List.of("Strings", "Math", "Bit Manipulation")),
                Map.entry(88, List.of("Arrays", "Two Pointers")),
                Map.entry(118, List.of("Arrays", "Dynamic Programming")),
                Map.entry(125, List.of("Strings", "Two Pointers")),
                Map.entry(136, List.of("Arrays", "Hashing", "Bit Manipulation")),
                Map.entry(141, List.of("Linked List", "Two Pointers")),
                Map.entry(169, List.of("Arrays", "Hashing")),
                Map.entry(206, List.of("Linked List", "Recursion")),
                Map.entry(217, List.of("Arrays", "Hashing")),
                Map.entry(242, List.of("Strings", "Hashing")),
                Map.entry(704, List.of("Arrays", "Binary Search")),

                // MEDIUM
                Map.entry(53, List.of("Arrays", "Dynamic Programming", "Greedy")),
                Map.entry(2, List.of("Linked List", "Math", "Recursion")),
                Map.entry(3, List.of("Strings", "Hashing", "Sliding Window")),
                Map.entry(5, List.of("Strings", "Dynamic Programming")),
                Map.entry(11, List.of("Arrays", "Two Pointers", "Greedy")),
                Map.entry(15, List.of("Arrays", "Two Pointers", "Sorting")),
                Map.entry(17, List.of("Strings", "Backtracking")),
                Map.entry(19, List.of("Linked List", "Two Pointers")),
                Map.entry(22, List.of("Strings", "Backtracking")),
                Map.entry(33, List.of("Arrays", "Binary Search")),
                Map.entry(34, List.of("Arrays", "Binary Search")),
                Map.entry(39, List.of("Arrays", "Backtracking")),
                Map.entry(46, List.of("Arrays", "Backtracking")),
                Map.entry(49, List.of("Strings", "Hashing")),
                Map.entry(55, List.of("Arrays", "Greedy", "Dynamic Programming")),
                Map.entry(56, List.of("Arrays", "Intervals", "Sorting")),
                Map.entry(62, List.of("Dynamic Programming")),
                Map.entry(73, List.of("Arrays")),
                Map.entry(102, List.of("Trees", "Queue")),
                Map.entry(200, List.of("Graphs", "Arrays")),

                // HARD
                Map.entry(4, List.of("Arrays", "Binary Search")),
                Map.entry(10, List.of("Strings", "Dynamic Programming")),
                Map.entry(23, List.of("Linked List", "Heap")),
                Map.entry(25, List.of("Linked List", "Recursion")),
                Map.entry(32, List.of("Strings", "Dynamic Programming", "Stack")),
                Map.entry(42, List.of("Arrays", "Two Pointers", "Stack")),
                Map.entry(76, List.of("Strings", "Hashing", "Sliding Window")),
                Map.entry(124, List.of("Trees", "Dynamic Programming")),
                Map.entry(295, List.of("Heap", "Design")),
                Map.entry(72, List.of("Strings", "Dynamic Programming"))
        );

        int insertedMappings = 0;

        for (Map.Entry<Integer, List<String>> entry : mappings.entrySet()) {

            Integer problemNumber = entry.getKey();

            var optionalProblem =
                    problemRepository.findByProblemNumber(problemNumber);

            if (optionalProblem.isEmpty()) {
                System.out.println(
                        "Problem not found: " + problemNumber
                );
                continue;
            }

            Problem problem = optionalProblem.get();

            for (String topicName : entry.getValue()) {

                var optionalTopic =
                        topicRepository.findByNameIgnoreCase(topicName);

                if (optionalTopic.isEmpty()) {
                    System.out.println(
                            "Topic not found: " + topicName
                    );
                    continue;
                }

                Topic topic = optionalTopic.get();

                if (problem.getTopics().add(topic)) {
                    insertedMappings++;
                }
            }

            problemRepository.save(problem);
        }

        System.out.println(
                "CodePath Mapping Seeder: "
                        + insertedMappings
                        + " problem-topic mappings inserted successfully."
        );
    }
}