package com.xiedi.controller;

import com.xiedi.pojo.Emp;
import com.xiedi.pojo.EmpQueryParam;
import com.xiedi.pojo.PageResult;
import com.xiedi.pojo.Result;
import com.xiedi.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("查询请求参数： {}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result insert(@RequestBody Emp emp){
        log.info("新增请求参数： {}", emp);
        empService.insert(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除请求参数： {}", ids.toString());
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改请求参数： {}", emp);
        empService.update(emp);
        return Result.success();
    }

}
