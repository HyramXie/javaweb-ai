package com.xiedi.service;

import com.xiedi.pojo.Clazz;
import com.xiedi.pojo.ClazzQueryParam;
import com.xiedi.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void delete(Integer id);

    void insert(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    List<Clazz> list();
}
