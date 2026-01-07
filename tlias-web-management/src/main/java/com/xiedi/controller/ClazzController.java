package com.xiedi.controller;

import com.xiedi.pojo.Clazz;
import com.xiedi.pojo.ClazzQueryParam;
import com.xiedi.pojo.PageResult;
import com.xiedi.pojo.Result;
import com.xiedi.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询");
        PageResult<Clazz> clazzs = clazzService.page(clazzQueryParam);
        return Result.success(clazzs);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级：{}", id);
        clazzService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result insert(@RequestBody Clazz clazz){
        log.info("添加班级：{}", clazz);
        clazzService.insert(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询班级：{}", id);
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("更新班级：{}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询全部班级");
        List<Clazz> clazzList = clazzService.list();
        return Result.success(clazzList);
    }
}
