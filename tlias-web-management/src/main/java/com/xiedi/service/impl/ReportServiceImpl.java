package com.xiedi.service.impl;

import com.xiedi.mapper.EmpMapper;
import com.xiedi.mapper.StudentMapper;
import com.xiedi.pojo.JobData;
import com.xiedi.pojo.StudentData;
import com.xiedi.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobData countJob() {
        List<Map<String, Object>> list = empMapper.countJob();
        List<Object> jobList = list.stream().map(data -> data.get("pos")).toList();
        List<Object> numList = list.stream().map(data -> data.get("num")).toList();
        return new JobData(jobList, numList);
    }

    @Override
    public List<Map<String, Object>> countSex() {
        return empMapper.countSex();
    }

    @Override
    public StudentData countStudent() {
        List<Map<String, Object>> list = studentMapper.countStudent();
        List<Object> clazzList = list.stream().map(data -> data.get("clazzName")).toList();
        List<Object> dataList = list.stream().map(data -> data.get("num")).toList();
        return new StudentData(clazzList, dataList);
    }

    @Override
    public List<Map<String, Object>> countDegree() {
        return studentMapper.countDegree();
    }
}
