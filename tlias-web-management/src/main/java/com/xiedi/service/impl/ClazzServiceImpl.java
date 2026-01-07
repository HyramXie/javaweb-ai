package com.xiedi.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.xiedi.mapper.ClazzMapper;
import com.xiedi.pojo.Clazz;
import com.xiedi.pojo.ClazzQueryParam;
import com.xiedi.pojo.PageResult;
import com.xiedi.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.page(clazzQueryParam);
        clazzList.forEach(clazz -> {
            if (LocalDate.now().isBefore(clazz.getBeginDate()))
                clazz.setStatus("未开班");
            else if (LocalDate.now().isAfter(clazz.getEndDate()))
                clazz.setStatus("已结课");
            else
                clazz.setStatus("在读");
        });
        Page<Clazz> page = (Page<Clazz>) clazzList;
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public void delete(Integer id) {
        clazzMapper.delete(id);
    }

    @Override
    public void insert(Clazz clazz) {
//        设置创建时间和修改时间
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> list() {
        return clazzMapper.list();
    }
}
