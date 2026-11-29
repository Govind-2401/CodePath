package com.codepath.backend.controller;

import com.codepath.backend.dto.HintRequest;
import com.codepath.backend.dto.HintResponse;
import com.codepath.backend.service.HintService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hints")
public class HintController {

    private final HintService hintService;

    public HintController(HintService hintService) {
        this.hintService = hintService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HintResponse createHint(
            @Valid @RequestBody HintRequest request
    ) {
        return hintService.createHint(request);
    }

    @GetMapping
    public List<HintResponse> getAllHints() {
        return hintService.getAllHints();
    }

    @GetMapping("/{id}")
    public HintResponse getHintById(@PathVariable Long id) {
        return hintService.getHintById(id);
    }

    @GetMapping("/problem/{problemId}")
    public List<HintResponse> getHintsByProblem(
            @PathVariable Long problemId
    ) {
        return hintService.getHintsByProblem(problemId);
    }

    @PutMapping("/{id}")
    public HintResponse updateHint(
            @PathVariable Long id,
            @Valid @RequestBody HintRequest request
    ) {
        return hintService.updateHint(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHint(@PathVariable Long id) {
        hintService.deleteHint(id);
    }
}