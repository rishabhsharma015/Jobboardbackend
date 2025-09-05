package com.job_board.JobBoardApp.service.impl;

import com.job_board.JobBoardApp.entity.Job;
import com.job_board.JobBoardApp.repository.JobRepository;
import com.job_board.JobBoardApp.service.JobService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        return jobRepository.findByTitleContainingIgnoreCaseOrCompanyContainingIgnoreCaseOrLocationContainingIgnoreCase(
                keyword, keyword, keyword
        );
    }

    @Override
    public List<Job> filterJobs(String location, String company) {
        return jobRepository.findByLocationIgnoreCaseAndCompanyIgnoreCase(location, company);
    }
}

