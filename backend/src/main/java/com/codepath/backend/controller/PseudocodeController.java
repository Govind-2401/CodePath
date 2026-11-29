package com.codepath.backend.controller;

import com.codepath.backend.dto.PseudocodeRequest;
import com.codepath.backend.dto.PseudocodeResponse;
import com.codepath.backend.service.PseudocodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pseudocodes")
public class PseudocodeController {

    private final PseudocodeService pseudocodeService;

    public PseudocodeController(PseudocodeService pseudocodeService) {
        this.pseudocodeService = pseudocodeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PseudocodeResponse createPseudocode(
            @Valid @RequestBody PseudocodeRequest request
    ) {
        return pseudocodeService.createPseudocode(request);
    }

    @GetMapping
    public List<PseudocodeResponse> getAllPseudocodes() {
        return pseudocodeService.getAllPseudocodes();
    }

    @GetMapping("/{id}")
    public PseudocodeResponse getPseudocodeById(
            @PathVariable Long id
    ) {
        return pseudocodeService.getPseudocodeById(id);
    }

    @GetMapping("/problem/{problemId}")
    public PseudocodeResponse getPseudocodeByProblem(
            @PathVariable Long problemId
    ) {
        return pseudocodeService.getPseudocodeByProblem(problemId);
    }

    @PutMapping("/{id}")
    public PseudocodeResponse updatePseudocode(
            @PathVariable Long id,
            @Valid @RequestBody PseudocodeRequest request
    ) {
        return pseudocodeService.updatePseudocode(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePseudocode(@PathVariable Long id) {
        pseudocodeService.deletePseudocode(id);
    }
}