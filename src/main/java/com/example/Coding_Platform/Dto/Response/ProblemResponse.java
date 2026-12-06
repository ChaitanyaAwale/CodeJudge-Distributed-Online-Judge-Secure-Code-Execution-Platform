package com.example.Coding_Platform.Dto.Response;
import com.example.Coding_Platform.Enum.Difficulty;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;


@Getter
@Builder
public class ProblemResponse {

    private Long id;

    private String title;

    private String slug;

    private String description;

    private Difficulty difficulty;

    private String constraints;

    private String inputFormat;

    private String outputFormat;

    private Integer timeLimitMs;

    private Integer memoryLimitMb;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
