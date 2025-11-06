package com.example.rjgz1.repository;

import com.example.rjgz1.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // 根据企业名称模糊查询
    List<Job> findByCompanyNameContaining(String companyName);

    // 根据岗位名称模糊查询
    List<Job> findByJobNameContaining(String jobName);

    // 根据工作地点查询
    List<Job> findByLocation(String location);
}