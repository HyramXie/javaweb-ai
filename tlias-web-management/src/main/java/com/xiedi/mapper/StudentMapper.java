package com.xiedi.mapper;


import com.xiedi.pojo.Student;
import com.xiedi.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> page(StudentQueryParam studentQueryParam);

    void delete(List<Integer> ids);

    void insert(Student student);

    Student getById(Integer id);

    void update(Student student);

    void updateViolation(Integer id, Integer score, LocalDateTime updateTime);

    List<Map<String, Object>> countStudent();

    List<Map<String, Object>> countDegree();
}
