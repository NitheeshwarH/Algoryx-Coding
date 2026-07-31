package com.mits.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CodeExecutionRequestDTO {
    private String compiler;
    private String code;
    private String input;
}

