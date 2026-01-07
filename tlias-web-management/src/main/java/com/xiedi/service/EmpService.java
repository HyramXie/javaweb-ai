package com.xiedi.service;

import com.xiedi.pojo.Emp;
import com.xiedi.pojo.EmpQueryParam;
import com.xiedi.pojo.PageResult;

import java.util.List;

public interface EmpService {

    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void insert(Emp emp);

    void delete(List<Integer> ids);

    Emp getById(Integer id);

    void update(Emp emp);
}
