-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS job_record CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE job_record;

-- 创建岗位表
CREATE TABLE IF NOT EXISTS job (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '岗位ID',
    company_name VARCHAR(255) NOT NULL COMMENT '企业名称',
    job_name VARCHAR(255) NOT NULL COMMENT '岗位名称',
    salary DECIMAL(10, 2) COMMENT '薪资',
    requirements TEXT COMMENT '具体要求',
    description TEXT COMMENT '岗位描述',
    location VARCHAR(255) COMMENT '工作地点',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 创建索引以提高查询性能
CREATE INDEX idx_company_name ON job(company_name);
CREATE INDEX idx_job_name ON job(job_name);
CREATE INDEX idx_location ON job(location);

-- 插入示例数据
INSERT INTO job (company_name, job_name, salary, requirements, description, location, create_time, update_time)
VALUES 
('阿里巴巴', 'Java开发工程师', 25000.00, '3年以上Java开发经验，熟悉Spring Boot框架', '负责电商平台后端开发', '杭州', NOW(), NOW()),
('腾讯', '前端开发工程师', 22000.00, '熟悉Vue/React框架，有大型项目经验', '负责微信小程序开发', '深圳', NOW(), NOW()),
('百度', '全栈开发工程师', 28000.00, '熟悉前后端技术栈，有分布式系统经验', '负责搜索业务开发', '北京', NOW(), NOW());