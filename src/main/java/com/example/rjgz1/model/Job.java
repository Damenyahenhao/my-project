package com.example.rjgz1.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;    // 企业名称
    private String jobName;        // 岗位名称
    private BigDecimal salary;     // 薪资
    private String requirements;   // 具体要求
    private String description;    // 岗位描述
    private String location;       // 工作地点
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}