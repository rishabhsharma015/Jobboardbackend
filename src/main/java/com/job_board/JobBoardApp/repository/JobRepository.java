package com.job_board.JobBoardApp.repository;

import com.job_board.JobBoardApp.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByTitleContainingIgnoreCaseOrCompanyContainingIgnoreCaseOrLocationContainingIgnoreCase(
            String title, String company, String location
    );

    List<Job> findByLocationIgnoreCaseAndCompanyIgnoreCase(String location, String company);
}

