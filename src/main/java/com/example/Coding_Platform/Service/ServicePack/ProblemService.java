package com.example.Coding_Platform.Service.ServicePack;

import com.example.Coding_Platform.Dto.Request.ProblemRequest;
import com.example.Coding_Platform.Dto.Response.ProblemResponse;

import java.util.List;

public interface ProblemService {

    ProblemResponse createProblem(ProblemRequest request);

    ProblemResponse getProblemById(Long id);

    ProblemResponse getProblemBySlug(String slug);

    List<ProblemResponse> getAllProblems();

    ProblemResponse updateProblem(Long id, ProblemRequest request);

    void deactivateProblem(Long id);
}