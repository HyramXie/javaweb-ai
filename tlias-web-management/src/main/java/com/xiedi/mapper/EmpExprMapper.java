package com.xiedi.mapper;

import com.xiedi.pojo.Emp;
import com.xiedi.pojo.EmpExpr;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    void insert(List<EmpExpr> empExprList);

    void delete(List<Integer> empIds);
}
