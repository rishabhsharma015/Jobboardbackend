package com.job_board.JobBoardApp.controller;

import com.job_board.JobBoardApp.entity.JobApplication;
import com.job_board.JobBoardApp.service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    public JobApplicationController(JobApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    public record ApplyResponse(Long applicationId, String jobTitle, String message) {}

    @PostMapping("/apply/{jobId}")
    public ResponseEntity<ApplyResponse> applyToJob(
            @PathVariable Long jobId,
            @RequestParam("cv") MultipartFile cvFile,
            Authentication authentication) throws IOException {

        Long userId = Long.parseLong(authentication.getName());
        JobApplication application = applicationService.applyToJob(jobId, userId, cvFile);

        ApplyResponse response = new ApplyResponse(
                application.getId(),
                application.getJob().getTitle(),
                "Applied successfully"
        );

        return ResponseEntity.ok(response);
    }

}
