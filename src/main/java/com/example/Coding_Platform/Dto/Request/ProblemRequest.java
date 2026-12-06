package com.example.Coding_Platform.Dto.Request;
import com.example.Coding_Platform.Enum.Difficulty;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProblemRequest {

    @NotBlank(message = "Problem title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @NotBlank(message = "Problem slug is required")
    @Size(max = 180, message = "Slug cannot exceed 180 characters")
    @Pattern(
            regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$",
            message = "Slug must contain lowercase letters, numbers and hyphens only"
    )
    private String slug;

    @NotBlank(message = "Problem description is required")
    private String description;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    private String constraints;

    private String inputFormat;

    private String outputFormat;

    @NotNull(message = "Time limit is required")
    @Min(value = 100, message = "Time limit must be at least 100 ms")
    @Max(value = 10000, message = "Time limit cannot exceed 10000 ms")
    private Integer timeLimitMs;

    @NotNull(message = "Memory limit is required")
    @Min(value = 16, message = "Memory limit must be at least 16 MB")
    @Max(value = 1024, message = "Memory limit cannot exceed 1024 MB")
    private Integer memoryLimitMb;
}
