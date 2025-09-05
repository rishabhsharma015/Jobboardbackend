package com.job_board.JobBoardApp.service;

import com.job_board.JobBoardApp.entity.Job;
import com.job_board.JobBoardApp.entity.JobApplication;
import com.job_board.JobBoardApp.entity.User;
import com.job_board.JobBoardApp.repository.JobApplicationRepository;
import com.job_board.JobBoardApp.repository.JobRepository;
import com.job_board.JobBoardApp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobApplicationService(JobApplicationRepository applicationRepository, JobRepository jobRepository, UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    public JobApplication applyToJob(Long jobId, Long userId, MultipartFile cvFile) throws IOException {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Save CV file locally (can be replaced with S3, Cloud, etc.)
        String uploadDir = "uploads/cv/";
        Files.createDirectories(Paths.get(uploadDir));
        String filePath = uploadDir + user.getId() + "_" + job.getId() + "_" + cvFile.getOriginalFilename();
        Path path = Paths.get(filePath);
        Files.write(path, cvFile.getBytes());

        JobApplication application = new JobApplication();
        application.setJob(job);
        application.setUser(user);
        application.setCvPath(filePath);
        application.setStatus("PENDING");

        return applicationRepository.save(application);
    }
}
