
package com.example.Coding_Platform.Service.ServicePack;

import com.example.Coding_Platform.Dto.Request.TestCaseRequest;
import com.example.Coding_Platform.Dto.Response.PublicTestCaseResponse;
import com.example.Coding_Platform.Dto.Response.TestCaseResponse;

import java.util.List;

public interface TestCaseService {

    // Create a test case for a problem
    TestCaseResponse createTestCase(Long problemId,TestCaseRequest request);

    // Retrieve all test cases (admin)
    List<TestCaseResponse> getAllTestCases(Long problemId);

    // Retrieve public test cases (users)
    List<PublicTestCaseResponse> getPublicTestCases(Long problemId);

    // Delete a test case
    void deleteTestCase(Long testCaseId);
}
