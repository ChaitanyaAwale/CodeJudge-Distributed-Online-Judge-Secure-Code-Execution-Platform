package com.example.Coding_Platform.Service.ServicesImpl;
import com.example.Coding_Platform.Dto.Request.ProblemRequest;
import com.example.Coding_Platform.Dto.Response.ProblemResponse;
import com.example.Coding_Platform.Entity.Problem;
import com.example.Coding_Platform.Repository.ProblemRepository;
import com.example.Coding_Platform.Service.ServicePack.ProblemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository problemRepository;

    @Override
    public ProblemResponse createProblem(ProblemRequest request) {

        if (problemRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException("Problem slug already exists");
        }

        Problem problem = Problem.builder()
                .title(request.getTitle())
                .slug(request.getSlug())
                .description(request.getDescription())
                .difficulty(request.getDifficulty())
                .constraints(request.getConstraints())
                .inputFormat(request.getInputFormat())
                .outputFormat(request.getOutputFormat())
                .timeLimitMs(request.getTimeLimitMs())
                .memoryLimitMb(request.getMemoryLimitMb())
                .active(true)
                .build();

        Problem savedProblem = problemRepository.save(problem);

        return mapToResponse(savedProblem);
    }

    @Override
    @Transactional(readOnly = true)
    public ProblemResponse getProblemById(Long id) {

        Problem problem = problemRepository.findById(id)
                .filter(Problem::getActive)
                .orElseThrow(() ->
                        new IllegalArgumentException("Problem not found"));

        return mapToResponse(problem);
    }

    @Override
    @Transactional(readOnly = true)
    public ProblemResponse getProblemBySlug(String slug) {

        Problem problem = problemRepository.findBySlug(slug)
                .filter(Problem::getActive)
                .orElseThrow(() ->
                        new IllegalArgumentException("Problem not found"));

        return mapToResponse(problem);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProblemResponse> getAllProblems() {

        return problemRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProblemResponse updateProblem(Long id, ProblemRequest request) {

        Problem problem = problemRepository.findById(id)
                .filter(Problem::getActive)
                .orElseThrow(() ->
                        new IllegalArgumentException("Problem not found"));

        boolean slugChanged = !problem.getSlug().equals(request.getSlug());

        if (slugChanged && problemRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException("Problem slug already exists");
        }

        problem.setTitle(request.getTitle());
        problem.setSlug(request.getSlug());
        problem.setDescription(request.getDescription());
        problem.setDifficulty(request.getDifficulty());
        problem.setConstraints(request.getConstraints());
        problem.setInputFormat(request.getInputFormat());
        problem.setOutputFormat(request.getOutputFormat());
        problem.setTimeLimitMs(request.getTimeLimitMs());
        problem.setMemoryLimitMb(request.getMemoryLimitMb());

        Problem updatedProblem = problemRepository.save(problem);

        return mapToResponse(updatedProblem);
    }

    @Override
    public void deactivateProblem(Long id) {

        Problem problem = problemRepository.findById(id)
                .filter(Problem::getActive)
                .orElseThrow(() ->
                        new IllegalArgumentException("Problem not found"));

        problem.setActive(false);

        problemRepository.save(problem);
    }

    private ProblemResponse mapToResponse(Problem problem) {

        return ProblemResponse.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .description(problem.getDescription())
                .difficulty(problem.getDifficulty())
                .constraints(problem.getConstraints())
                .inputFormat(problem.getInputFormat())
                .outputFormat(problem.getOutputFormat())
                .timeLimitMs(problem.getTimeLimitMs())
                .memoryLimitMb(problem.getMemoryLimitMb())
                .createdAt(problem.getCreatedAt())
                .updatedAt(problem.getUpdatedAt())
                .build();
    }
}