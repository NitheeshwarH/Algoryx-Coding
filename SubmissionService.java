//package com.mits.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import com.mits.Exception.InvalidIdException;
//import com.mits.model.Submission;
//import com.mits.repository.SubmissionRepo;
//
//
//@Service
//public class SubmissionService {
//@Autowired
//SubmissionRepo repo;
//
//public List<Submission> getAll() {
//	// TODO Auto-generated method stub
//	return repo.findAll();
//}
//
//public Submission getById(int id) {
//	// TODO Auto-generated method stub
//	return repo.findById(id).orElseThrow(()->new InvalidIdException("Invalid id "));
//}
//
//public List<Submission> getByUser(int userId) {
//	// TODO Auto-generated method stub
//	return repo.findByUser_Id(userId);
//}
//
//public List<Submission> getByProbid(int problemId) {
//	// TODO Auto-generated method stub
//	return repo.findByQuestion_Id(problemId);
//}
//
//public List<Submission> getByUserAndProb(int u,int p){
//	return repo.findByUser_IdAndQuestion_Id(u,p);
//}
//
//
//}
package com.mits.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.Exception.InvalidIdException;
import com.mits.dto.CodeExecutionResultDTO;
import com.mits.dto.SubmissionRequestDTO;
import com.mits.dto.SubmissionResponseDTO;
import com.mits.dto.TestCaseResultDTO;
import com.mits.model.Problem;
import com.mits.model.Submission;
import com.mits.model.Testcases;
import com.mits.model.User;
import com.mits.repository.ProblemRepo;
import com.mits.repository.SubmissionRepo;
import com.mits.repository.TestcaseRepo;
import com.mits.repository.UserRepo;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepo repo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProblemRepo problemRepo;

    @Autowired
    private TestcaseRepo testCaseRepo;

    @Autowired
    private OnlineCompilerService onlineCompilerService;

    public List<Submission> getAll() {
        return repo.findAll();
    }

    public Submission getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new InvalidIdException("Invalid Submission Id"));
    }

    public List<Submission> getByUser(int userId) {
        return repo.findByUser_Id(userId);
    }

    public List<Submission> getByProbid(int problemId) {
        return repo.findByQuestion_Id(problemId);
    }

    public List<Submission> getByUserAndProb(int userId, int problemId) {
        return repo.findByUser_IdAndQuestion_Id(userId, problemId);
    }
    
    public void deleteById(Submission s) {
    	repo.delete(s);
    }
    
    public SubmissionResponseDTO runSubmission(SubmissionRequestDTO request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new InvalidIdException("Invalid User Id"));

        Problem problem = problemRepo.findById(request.getQuestionId())
                .orElseThrow(() -> new InvalidIdException("Invalid Problem Id"));

        List<Testcases> testCases =
                testCaseRepo.findByQuestion_Id(problem.getId());

        int passed = 0;
        int maxMemory = 0;
        int maxTime = 0;

        String finalStatus = "Accepted";
        String errorMessage = "";

        List<TestCaseResultDTO> results = new ArrayList<>();

        for (Testcases tc : testCases) {

            CodeExecutionResultDTO result =
                    onlineCompilerService.execute(
                            request.getLanguage(),
                            request.getCode(),
                            tc.getInput());

            TestCaseResultDTO dto = new TestCaseResultDTO();

            dto.setTestCaseId(tc.getId());
            dto.setHidden(tc.getHidden());
            dto.setExpectedOutput(tc.getExpectedOutput());

            String actualOutput =
                    result.getOutput() == null ? "" : result.getOutput().trim();

            dto.setActualOutput(actualOutput);

            if (result.getError() != null && !result.getError().isBlank()) {

                dto.setPassed(false);
                dto.setError(result.getError());

                finalStatus = "Runtime Error";
                errorMessage = result.getError();

                results.add(dto);
                break;
            }
            
            if ((Double.parseDouble(result.getTime())/1000.0) >Double.parseDouble(problem.getMaxTimeLimit())) {

                dto.setPassed(false);
                dto.setError("Time Limit Exceeded");

                finalStatus = "Time Limit Exceeded";
                errorMessage = "Time Limit Exceeded";

                results.add(dto);
                break;
            }
            System.out.println(Integer.valueOf(result.getMemory()));
            System.out.println(Integer.valueOf(problem.getMaxMemoryLimit()));
            if ((Integer.valueOf(result.getMemory())/1024.0) > Integer.valueOf(problem.getMaxMemoryLimit())) {

                dto.setPassed(false);
                dto.setError("Memory Limit Exceeded");

                finalStatus = "Memory Limit Exceeded";
                errorMessage = "Memory Limit Exceeded";

                results.add(dto);
                break;
            }

            if (actualOutput.equals(tc.getExpectedOutput().trim())) {

                dto.setPassed(true);
                passed++;

            } else {

                dto.setPassed(false);
                finalStatus = "Wrong Answer";
            }

            results.add(dto);

            try {
                maxMemory = Math.max(maxMemory,
                        Integer.parseInt(result.getMemory()));
            } catch (Exception e) {
            }

            try {
                maxTime = Math.max(maxTime,
                        (int) Double.parseDouble(result.getTime()));
            } catch (Exception e) {
            }
        }

        if (passed == testCases.size()) {
            finalStatus = "Accepted";
        }

        Submission submission = new Submission();

        submission.setCode(request.getCode());
        submission.setLanguage(request.getLanguage());
        submission.setStatus(finalStatus);
        submission.setPassedTestCases(passed);
        submission.setTotalTestCases(testCases.size());
        submission.setMemoryLimit(maxMemory);
        submission.setTimeLimit(maxTime);
        submission.setUser(user);
        submission.setQuestion(problem);

        Submission saved = repo.save(submission);

        SubmissionResponseDTO response = new SubmissionResponseDTO();

        response.setId(saved.getId());
        response.setStatus(saved.getStatus());
        response.setPassedTestCases(saved.getPassedTestCases());
        response.setTotalTestCases(saved.getTotalTestCases());
        response.setMemoryUsed(saved.getMemoryLimit());
        response.setTimeTaken(saved.getTimeLimit());
        response.setErrorMessage(errorMessage);
        response.setSubmittedAt(saved.getSubmittedAt());
        response.setTestCases(results);

        return response;
    }
}