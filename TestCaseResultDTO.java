package com.mits.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestCaseResultDTO {
    private Integer testCaseId;
    private boolean passed;
    private String expectedOutput;
    private String actualOutput;
    private String error;
    private boolean hidden;
}