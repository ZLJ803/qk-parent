package com.qk.management.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.entity.Dept;
import com.qk.management.mapper.DeptMapper;
import com.qk.management.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author ZLJ
 * @date 2025/9/29 10:32
 * @Description The implementation class of the department management business layer
 */
@Service
@SuppressWarnings("all")
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public PageResult<Dept> page(String name, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<Dept> list = deptMapper.list(name, status);
        Page<Dept> rs =  (Page<Dept>) list;
        return PageResult.<Dept>builder()
                .total(new Long(rs.getTotal()).intValue())
                .rows(rs.getResult())
                .build();

    }
    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }
}
