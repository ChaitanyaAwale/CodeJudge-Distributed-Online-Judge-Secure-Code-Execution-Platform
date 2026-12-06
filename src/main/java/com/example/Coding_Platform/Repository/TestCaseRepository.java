package com.example.Coding_Platform.Repository;

import com.example.Coding_Platform.Entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
    // Retrieve all test cases for a particular problem
    List<TestCase> findByProblemId(Long problemId);

    // Retrieve only public test cases
    List<TestCase> findByProblemIdAndHiddenFalse(Long problemId);

    // Retrieve only hidden test cases
    List<TestCase> findByProblemIdAndHiddenTrue(Long problemId);
}