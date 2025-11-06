package com.example.rjgz1.controller;

import com.example.rjgz1.model.Job;
import com.example.rjgz1.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService jobService;

    // 根路径重定向到jobs列表
    @GetMapping("/")
    public String redirectToJobs() {
        return "redirect:/jobs";
    }

    // 显示所有岗位列表
    @GetMapping("/jobs")
    public String getAllJobs(Model model) {
        List<Job> jobs = new ArrayList<>();
        try {
            jobs = jobService.getAllJobs();
        } catch (Exception e) {
            // 处理数据库连接异常
            System.err.println("数据库连接异常: " + e.getMessage());
        }
        model.addAttribute("jobs", jobs);
        model.addAttribute("studentInfo", "20234282 马浩楠");
        return "job-list";
    }

    // 显示添加岗位的表单
    @GetMapping("/jobs/add")
    public String showAddForm(Model model) {
        model.addAttribute("job", new Job());
        model.addAttribute("studentInfo", "20234282 马浩楠");
        return "job-form";
    }

    // 保存新岗位
    @PostMapping("/jobs/save")
    public String saveJob(@ModelAttribute Job job) {
        try {
            jobService.saveJob(job);
        } catch (Exception e) {
            // 处理保存异常
            System.err.println("保存岗位异常: " + e.getMessage());
        }
        return "redirect:/jobs";
    }

    // 显示编辑岗位的表单
    @GetMapping("/jobs/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Job job = jobService.getJobById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid job ID: " + id));
            model.addAttribute("job", job);
        } catch (Exception e) {
            model.addAttribute("job", new Job());
        }
        model.addAttribute("studentInfo", "20234282 马浩楠");
        return "job-form";
    }

    // 删除岗位
    @GetMapping("/jobs/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        try {
            jobService.deleteJob(id);
        } catch (Exception e) {
            // 处理删除异常
            System.err.println("删除岗位异常: " + e.getMessage());
        }
        return "redirect:/jobs";
    }

    // 搜索岗位
    @GetMapping("/jobs/search")
    public String searchJobs(
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String jobName,
            @RequestParam(required = false) String location,
            Model model) {
        
        List<Job> jobs = new ArrayList<>();
        
        try {
            if (companyName != null && !companyName.isEmpty()) {
                jobs = jobService.searchJobsByCompanyName(companyName);
            } else if (jobName != null && !jobName.isEmpty()) {
                jobs = jobService.searchJobsByJobName(jobName);
            } else if (location != null && !location.isEmpty()) {
                jobs = jobService.searchJobsByLocation(location);
            } else {
                jobs = jobService.getAllJobs();
            }
        } catch (Exception e) {
            // 处理搜索异常
            System.err.println("搜索岗位异常: " + e.getMessage());
        }
        
        model.addAttribute("jobs", jobs);
        model.addAttribute("studentInfo", "20234282 马浩楠");
        model.addAttribute("companyName", companyName);
        model.addAttribute("jobName", jobName);
        model.addAttribute("location", location);
        
        return "job-list";
    }
}