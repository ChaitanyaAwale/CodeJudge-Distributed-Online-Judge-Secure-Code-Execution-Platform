
package com.example.Coding_Platform.Dto.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicTestCaseResponse {

    private Long id;

    private String input;

    private String expectedOutput;
}
