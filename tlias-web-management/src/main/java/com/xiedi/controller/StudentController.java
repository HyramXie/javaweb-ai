package com.xiedi.controller;

import com.xiedi.pojo.PageResult;
import com.xiedi.pojo.Result;
import com.xiedi.pojo.Student;
import com.xiedi.pojo.StudentQueryParam;
import com.xiedi.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询");
        PageResult<Student> students = studentService.page(studentQueryParam);
        return Result.success(students);
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学生：{}", ids.toString());
        studentService.delete(ids);
        return Result.success();
    }

    @PostMapping
    public Result insert(@RequestBody Student student){
        log.info("添加学生：{}", student.toString());
        studentService.insert(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询学生：{}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("更新学生：{}", student.toString());
        studentService.update(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("更新学生违纪信息：id={}, score={}", id, score);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
