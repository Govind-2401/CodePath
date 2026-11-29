package com.codepath.backend.service;

import com.codepath.backend.dto.PseudocodeRequest;
import com.codepath.backend.dto.PseudocodeResponse;

import java.util.List;

public interface PseudocodeService {

    PseudocodeResponse createPseudocode(PseudocodeRequest request);

    List<PseudocodeResponse> getAllPseudocodes();

    PseudocodeResponse getPseudocodeById(Long id);

    PseudocodeResponse getPseudocodeByProblem(Long problemId);

    PseudocodeResponse updatePseudocode(Long id, PseudocodeRequest request);

    void deletePseudocode(Long id);
}