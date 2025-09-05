package com.job_board.JobBoardApp.controller;

import com.job_board.JobBoardApp.entity.Job;
import com.job_board.JobBoardApp.service.JobService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/create")
    public Job createJob(@RequestBody Job job) {
        System.out.println(job.getCompany() + " "+ job.getDescription()+" "+ job.getExpiryDate()+" "+ job.getTitle());
        return jobService.createJob(job);
    }

    @GetMapping("/job-list")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/search")
    public List<Job> searchJobs(@RequestParam String keyword) {
        return jobService.searchJobs(keyword);
    }

    @GetMapping("/filter")
    public List<Job> filterJobs(@RequestParam String location, @RequestParam String company) {
        return jobService.filterJobs(location, company);
    }
}

