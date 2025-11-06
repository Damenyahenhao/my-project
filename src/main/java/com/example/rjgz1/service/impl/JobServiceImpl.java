package com.example.rjgz1.service.impl;

import com.example.rjgz1.model.Job;
import com.example.rjgz1.repository.JobRepository;
import com.example.rjgz1.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    @Override
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    @Override
    public List<Job> searchJobsByCompanyName(String companyName) {
        return jobRepository.findByCompanyNameContaining(companyName);
    }

    @Override
    public List<Job> searchJobsByJobName(String jobName) {
        return jobRepository.findByJobNameContaining(jobName);
    }

    @Override
    public List<Job> searchJobsByLocation(String location) {
        return jobRepository.findByLocation(location);
    }
}