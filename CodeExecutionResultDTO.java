package com.mits.dto;

import lombok.Data;

@Data
public class CodeExecutionResultDTO {
    private String output;
    private String error;
    private String status;
    private Integer exitCode;
    private String time;
    private String memory;
}