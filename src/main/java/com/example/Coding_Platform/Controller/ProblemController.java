package com.example.Coding_Platform.Controller;


import com.example.Coding_Platform.Dto.Request.ProblemRequest;
import com.example.Coding_Platform.Dto.Response.ProblemResponse;
import com.example.Coding_Platform.Service.ServicePack.ProblemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;

    // Create a new problem
    @PostMapping
    public ResponseEntity<ProblemResponse> createProblem(
            @Valid @RequestBody ProblemRequest request) {

        ProblemResponse response =
                problemService.createProblem(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all active problems
    @GetMapping
    public ResponseEntity<List<ProblemResponse>> getAllProblems() {

        return ResponseEntity.ok(
                problemService.getAllProblems()
        );
    }

    // Get problem by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProblemResponse> getProblemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                problemService.getProblemById(id)
        );
    }

    // Get problem by slug
    @GetMapping("/slug/{slug}")
    public ResponseEntity<ProblemResponse> getProblemBySlug(
            @PathVariable String slug) {

        return ResponseEntity.ok(
                problemService.getProblemBySlug(slug)
        );
    }

    // Update a problem
    @PutMapping("/{id}")
    public ResponseEntity<ProblemResponse> updateProblem(
            @PathVariable Long id,
            @Valid @RequestBody ProblemRequest request) {

        return ResponseEntity.ok(
                problemService.updateProblem(id, request)
        );
    }

    // Deactivate a problem
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateProblem(
            @PathVariable Long id) {

        problemService.deactivateProblem(id);

        return ResponseEntity.noContent().build();
    }
}

