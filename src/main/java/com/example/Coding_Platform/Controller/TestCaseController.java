
package com.example.Coding_Platform.Controller;

import com.example.Coding_Platform.Dto.Request.TestCaseRequest;
import com.example.Coding_Platform.Dto.Response.PublicTestCaseResponse;
import com.example.Coding_Platform.Dto.Response.TestCaseResponse;
import com.example.Coding_Platform.Service.ServicePack.TestCaseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class TestCaseController {

    private final TestCaseService testCaseService;

    // ADMIN: Create a test case
    @PostMapping("/problems/{problemId}/test-cases")
    public ResponseEntity<TestCaseResponse> createTestCase(
            @PathVariable Long problemId,
            @Valid @RequestBody TestCaseRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(testCaseService.createTestCase(problemId, request));
    }

    // ADMIN: Retrieve all test cases
    @GetMapping("/problems/{problemId}/test-cases")
    public ResponseEntity<List<TestCaseResponse>> getAllTestCases(
            @PathVariable Long problemId) {

        return ResponseEntity.ok(
                testCaseService.getAllTestCases(problemId));
    }

    // PUBLIC: Retrieve only public test cases
    @GetMapping("/problems/{problemId}/test-cases/public")
    public ResponseEntity<List<PublicTestCaseResponse>> getPublicTestCases(
            @PathVariable Long problemId) {

        return ResponseEntity.ok(
                testCaseService.getPublicTestCases(problemId));
    }

    // ADMIN: Delete a test case
    @DeleteMapping("/test-cases/{testCaseId}")
    public ResponseEntity<Void> deleteTestCase(
            @PathVariable Long testCaseId) {

        testCaseService.deleteTestCase(testCaseId);

        return ResponseEntity.noContent().build();
    }
}
