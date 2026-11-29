package com.codepath.backend.service.impl;

import com.codepath.backend.dto.PseudocodeRequest;
import com.codepath.backend.dto.PseudocodeResponse;
import com.codepath.backend.entity.Problem;
import com.codepath.backend.entity.Pseudocode;
import com.codepath.backend.exception.DuplicateResourceException;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.PseudocodeRepository;
import com.codepath.backend.service.PseudocodeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PseudocodeServiceImpl implements PseudocodeService {

    private final PseudocodeRepository pseudocodeRepository;
    private final ProblemRepository problemRepository;

    public PseudocodeServiceImpl(
            PseudocodeRepository pseudocodeRepository,
            ProblemRepository problemRepository
    ) {
        this.pseudocodeRepository = pseudocodeRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public PseudocodeResponse createPseudocode(PseudocodeRequest request) {

        Problem problem = getProblem(request.getProblemId());

        if (pseudocodeRepository.existsByProblemId(request.getProblemId())) {
            throw new DuplicateResourceException(
                    "Pseudocode already exists for this problem"
            );
        }

        Pseudocode pseudocode = new Pseudocode();
        pseudocode.setContent(request.getContent());
        pseudocode.setProblem(problem);

        return mapToResponse(pseudocodeRepository.save(pseudocode));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PseudocodeResponse> getAllPseudocodes() {
        return pseudocodeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PseudocodeResponse getPseudocodeById(Long id) {
        return mapToResponse(getPseudocode(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PseudocodeResponse getPseudocodeByProblem(Long problemId) {

        getProblem(problemId);

        Pseudocode pseudocode = pseudocodeRepository
                .findByProblemId(problemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pseudocode not found for problem id: " + problemId
                        )
                );

        return mapToResponse(pseudocode);
    }

    @Override
    public PseudocodeResponse updatePseudocode(
            Long id,
            PseudocodeRequest request
    ) {
        Pseudocode pseudocode = getPseudocode(id);
        Problem problem = getProblem(request.getProblemId());

        pseudocodeRepository.findByProblemId(request.getProblemId())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Pseudocode already exists for this problem"
                    );
                });

        pseudocode.setContent(request.getContent());
        pseudocode.setProblem(problem);

        return mapToResponse(pseudocodeRepository.save(pseudocode));
    }

    @Override
    public void deletePseudocode(Long id) {
        Pseudocode pseudocode = getPseudocode(id);
        pseudocodeRepository.delete(pseudocode);
    }

    private Pseudocode getPseudocode(Long id) {
        return pseudocodeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pseudocode not found with id: " + id
                        )
                );
    }

    private Problem getProblem(Long id) {
        return problemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Problem not found with id: " + id
                        )
                );
    }

    private PseudocodeResponse mapToResponse(Pseudocode pseudocode) {
        return new PseudocodeResponse(
                pseudocode.getId(),
                pseudocode.getContent(),
                pseudocode.getProblem().getId(),
                pseudocode.getCreatedAt(),
                pseudocode.getUpdatedAt()
        );
    }
}