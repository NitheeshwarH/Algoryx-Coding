package com.mits.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionResponseDTO {
    private Integer id;
    private String status;
    private Integer passedTestCases;
    private Integer totalTestCases;
    private Integer memoryUsed;
    private Integer timeTaken;
    private String errorMessage;
    private List<TestCaseResultDTO> testCases;
    private LocalDateTime submittedAt;
}