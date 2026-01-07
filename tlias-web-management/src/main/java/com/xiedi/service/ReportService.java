package com.xiedi.service;

import com.xiedi.pojo.JobData;
import com.xiedi.pojo.StudentData;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobData countJob();

    List<Map<String, Object>> countSex();

    StudentData countStudent();

    List<Map<String, Object>> countDegree();
}
