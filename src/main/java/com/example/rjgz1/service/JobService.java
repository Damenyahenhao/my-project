package com.example.rjgz1.service;

import com.example.rjgz1.model.Job;

import java.util.List;
import java.util.Optional;

public interface JobService {

    List<Job> getAllJobs();

    Optional<Job> getJobById(Long id);

    Job saveJob(Job job);

    void deleteJob(Long id);

    List<Job> searchJobsByCompanyName(String companyName);

    List<Job> searchJobsByJobName(String jobName);

    List<Job> searchJobsByLocation(String location);
}