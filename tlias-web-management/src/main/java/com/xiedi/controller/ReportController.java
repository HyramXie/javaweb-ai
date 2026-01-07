package com.xiedi.controller;

import com.xiedi.pojo.JobData;
import com.xiedi.pojo.Result;
import com.xiedi.pojo.StudentData;
import com.xiedi.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;
    @GetMapping("/empJobData")
    public Result empJobData(){
        JobData jobData = reportService.countJob();
        return Result.success(jobData);
    }

    @GetMapping("/empGenderData")
    public Result empSexData(){
        List<Map<String, Object>> list = reportService.countSex();
        return Result.success(list);
    }

    @GetMapping("/studentCountData")
    public Result studentCountData(){
        StudentData studentData = reportService.countStudent();
        return Result.success(studentData);
    }

    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
        List<Map<String, Object>> list = reportService.countDegree();
        return Result.success(list);
    }
}
