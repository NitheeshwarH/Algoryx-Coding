package com.mits.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mits.dto.CodeExecutionRequestDTO;
import com.mits.dto.CodeExecutionResultDTO;

@Service
public class OnlineCompilerService {
	 @Autowired
	    private RestTemplate restTemplate;

	    @Value("${onlinecompiler.api.key}")
	    private String apiKey;

	    private static final String API_URL = "https://api.onlinecompiler.io/api/run-code-sync/";
	    
	    public CodeExecutionResultDTO execute(String compiler, String code, String input) {
	        HttpHeaders headers = new HttpHeaders();
	        headers.set("Authorization", apiKey);
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        input = input.replace("\\n", "\n");
	        System.out.println("Compiler = " + compiler);
	        System.out.println("Input = " + input);
	        CodeExecutionRequestDTO requestBody = new CodeExecutionRequestDTO(compiler, code, input);
	        HttpEntity<CodeExecutionRequestDTO> entity = new HttpEntity<>(requestBody, headers);

	        ResponseEntity<CodeExecutionResultDTO> response =
	                restTemplate.postForEntity(API_URL, entity, CodeExecutionResultDTO.class);
            System.out.println(response.getBody());
	        return response.getBody();
	    }

}
