package com.example.Coding_Platform.Repository;

import com.example.Coding_Platform.Entity.Problem;
import com.example.Coding_Platform.Enum.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
    Optional<Problem> findBySlug(String slug);

    boolean existsBySlug(String slug);

    List<Problem> findByActiveTrue();

    List<Problem> findByDifficultyAndActiveTrue(Difficulty difficulty);

    List<Problem> findByTitleContainingIgnoreCaseAndActiveTrue(String title);

    List<Problem> findByDifficultyAndTitleContainingIgnoreCaseAndActiveTrue(
            Difficulty difficulty,
            String title
    );
}