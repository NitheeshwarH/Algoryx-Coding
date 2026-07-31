package com.mits.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor
public class SubmissionRequestDTO {
	private Integer userId;
    private Integer questionId;
    private String code;
    private String language;
}
