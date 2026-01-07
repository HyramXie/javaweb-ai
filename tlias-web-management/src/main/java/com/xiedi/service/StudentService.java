package com.xiedi.service;

import com.xiedi.pojo.PageResult;
import com.xiedi.pojo.Student;
import com.xiedi.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void delete(List<Integer> list);

    void insert(Student student);

    Student getById(Integer id);

    void update(Student student);

    void updateViolation(Integer id, Integer score);
}
