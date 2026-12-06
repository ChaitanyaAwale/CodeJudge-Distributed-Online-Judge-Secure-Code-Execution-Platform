
package com.example.Coding_Platform.Service.ServicesImpl;

import com.example.Coding_Platform.Dto.Request.TestCaseRequest;
import com.example.Coding_Platform.Dto.Response.PublicTestCaseResponse;
import com.example.Coding_Platform.Dto.Response.TestCaseResponse;
import com.example.Coding_Platform.Entity.Problem;
import com.example.Coding_Platform.Entity.TestCase;
import com.example.Coding_Platform.Repository.ProblemRepository;
import com.example.Coding_Platform.Repository.TestCaseRepository;
import com.example.Coding_Platform.Service.ServicePack.TestCaseService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TestCaseServiceImpl implements TestCaseService {

    private final TestCaseRepository testCaseRepository;
    private final ProblemRepository problemRepository;

    @Override
    public TestCaseResponse createTestCase(Long problemId,TestCaseRequest request) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new RuntimeException("Problem not found"));

        if (!Boolean.TRUE.equals(problem.getActive())) {
            throw new RuntimeException("Cannot add test cases to an inactive problem");
        }

        TestCase testCase = TestCase.builder()
                .problem(problem)
                .input(request.getInput())
                .expectedOutput(request.getExpectedOutput())
                .hidden(request.getHidden())
                .build();

        TestCase savedTestCase = testCaseRepository.save(testCase);

        return mapToTestCaseResponse(savedTestCase);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TestCaseResponse> getAllTestCases(Long problemId) {

        if (!problemRepository.existsById(problemId)) {
            throw new RuntimeException("Problem not found");
        }

        return testCaseRepository.findByProblemId(problemId)
                .stream()
                .map(this::mapToTestCaseResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PublicTestCaseResponse> getPublicTestCases(Long problemId) {

        if (!problemRepository.existsById(problemId)) {
            throw new RuntimeException("Problem not found");
        }

        return testCaseRepository.findByProblemIdAndHiddenFalse(problemId)
                .stream()
                .map(this::mapToPublicTestCaseResponse)
                .toList();
    }

    @Override
    public void deleteTestCase(Long testCaseId) {

        TestCase testCase = testCaseRepository.findById(testCaseId)
                .orElseThrow(() ->
                        new RuntimeException("Test case not found"));

        testCaseRepository.delete(testCase);
    }

    // Entity to admin response DTO
    private TestCaseResponse mapToTestCaseResponse(TestCase testCase) {

        return TestCaseResponse.builder()
                .id(testCase.getId())
                .problemId(testCase.getProblem().getId())
                .input(testCase.getInput())
                .expectedOutput(testCase.getExpectedOutput())
                .hidden(testCase.getHidden())
                .createdAt(testCase.getCreatedAt())
                .build();
    }

    // Entity to public response DTO
    private PublicTestCaseResponse mapToPublicTestCaseResponse(TestCase testCase) {

        return PublicTestCaseResponse.builder()
                .id(testCase.getId())
                .input(testCase.getInput())
                .expectedOutput(testCase.getExpectedOutput())
                .build();
    }
}
