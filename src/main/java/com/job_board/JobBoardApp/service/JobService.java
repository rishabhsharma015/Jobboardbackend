package com.job_board.JobBoardApp.service;

import com.job_board.JobBoardApp.entity.Job;

import java.util.List;

public interface JobService {
    Job createJob(Job job);
    List<Job> getAllJobs();
    List<Job> searchJobs(String keyword);
    List<Job> filterJobs(String location, String company);
}

