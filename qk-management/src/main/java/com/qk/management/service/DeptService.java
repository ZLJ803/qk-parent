package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Dept;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/9/29 10:31
 * @Description interfaceForDepartmentalBusinessManagement
 */
@SuppressWarnings("all")
public interface DeptService {
    void addDept(Dept dept);

    PageResult<Dept> page(String name, Integer status, Integer page, Integer pageSize);

    Dept getById(Integer id);

    void update(Dept dept);

    void deleteById(Integer id);

    List<Dept> selectAll();
}
