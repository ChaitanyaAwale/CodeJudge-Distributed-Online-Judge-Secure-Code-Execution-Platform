
package com.example.Coding_Platform.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCaseRequest {


    @NotBlank(message = "Input is required")
    @Size(max = 10000, message = "Input is too large")
    private String input;

    @NotBlank(message = "Expected output is required")
    @Size(max = 10000, message = "Expected output is too large")
    private String expectedOutput;

    @NotNull(message = "Hidden status is required")
    private Boolean hidden;
}
