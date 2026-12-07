package com.codepath.backend.seeder;

import com.codepath.backend.entity.Problem;
import com.codepath.backend.repository.ProblemRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import org.springframework.core.annotation.Order;

import java.io.InputStream;
import java.util.List;

@Order(1)
@Component
public class ProblemDataSeeder implements CommandLineRunner {

    private final ProblemRepository problemRepository;
    private final ObjectMapper objectMapper;

    public ProblemDataSeeder(
            ProblemRepository problemRepository,
            ObjectMapper objectMapper) {

        this.problemRepository = problemRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {

        ClassPathResource resource =
                new ClassPathResource("data/problems.json");

        try (InputStream inputStream = resource.getInputStream()) {

            List<Problem> problems = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Problem>>() {}
            );

            int insertedCount = 0;

            for (Problem problem : problems) {

                if (problemRepository
                        .findByProblemNumber(problem.getProblemNumber())
                        .isEmpty()) {

                    problemRepository.save(problem);
                    insertedCount++;
                }
            }

            System.out.println(
                    "CodePath Seeder: " + insertedCount
                            + " problems inserted successfully."
            );
        }
    }
}