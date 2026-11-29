package com.codepath.backend.service;

import com.codepath.backend.dto.HintRequest;
import com.codepath.backend.dto.HintResponse;

import java.util.List;

public interface HintService {

    HintResponse createHint(HintRequest request);

    List<HintResponse> getAllHints();

    HintResponse getHintById(Long id);

    List<HintResponse> getHintsByProblem(Long problemId);

    HintResponse updateHint(Long id, HintRequest request);

    void deleteHint(Long id);
}