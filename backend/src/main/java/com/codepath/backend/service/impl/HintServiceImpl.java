package com.codepath.backend.service.impl;

import com.codepath.backend.dto.HintRequest;
import com.codepath.backend.dto.HintResponse;
import com.codepath.backend.entity.Hint;
import com.codepath.backend.entity.Problem;
import com.codepath.backend.exception.DuplicateResourceException;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.HintRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.service.HintService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HintServiceImpl implements HintService {

    private final HintRepository hintRepository;
    private final ProblemRepository problemRepository;

    public HintServiceImpl(
            HintRepository hintRepository,
            ProblemRepository problemRepository
    ) {
        this.hintRepository = hintRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public HintResponse createHint(HintRequest request) {

        Problem problem = getProblem(request.getProblemId());

        if (hintRepository.existsByProblemIdAndHintOrder(
                request.getProblemId(), request.getHintOrder())) {
            throw new DuplicateResourceException(
                    "Hint order already exists for this problem"
            );
        }

        Hint hint = new Hint();
        hint.setContent(request.getContent());
        hint.setHintOrder(request.getHintOrder());
        hint.setProblem(problem);

        return mapToResponse(hintRepository.save(hint));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HintResponse> getAllHints() {
        return hintRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HintResponse getHintById(Long id) {
        return mapToResponse(getHint(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HintResponse> getHintsByProblem(Long problemId) {

        getProblem(problemId);

        return hintRepository
                .findByProblemIdOrderByHintOrderAsc(problemId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public HintResponse updateHint(Long id, HintRequest request) {

        Hint hint = getHint(id);
        Problem problem = getProblem(request.getProblemId());

        boolean duplicateOrder =
                hintRepository.existsByProblemIdAndHintOrderAndIdNot(
                        request.getProblemId(),
                        request.getHintOrder(),
                        id
                );

        if (duplicateOrder) {
            throw new DuplicateResourceException(
                    "Hint order already exists for this problem"
            );
        }

        hint.setContent(request.getContent());
        hint.setHintOrder(request.getHintOrder());
        hint.setProblem(problem);

        return mapToResponse(hintRepository.save(hint));
    }

    @Override
    public void deleteHint(Long id) {
        Hint hint = getHint(id);
        hintRepository.delete(hint);
    }

    private Hint getHint(Long id) {
        return hintRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hint not found with id: " + id)
                );
    }

    private Problem getProblem(Long id) {
        return problemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Problem not found with id: " + id)
                );
    }

    private HintResponse mapToResponse(Hint hint) {
        return new HintResponse(
                hint.getId(),
                hint.getContent(),
                hint.getHintOrder(),
                hint.getProblem().getId(),
                hint.getCreatedAt()
        );
    }
}