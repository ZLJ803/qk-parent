package com.qk.management.service.impl;

import com.qk.common.PageResult;
import com.qk.entity.Role;
import com.qk.management.mapper.RoleMapper;
import com.qk.management.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 *@author ZLJ
 *@date 2025/10/8 13:37
 *@Description
 */
@Service
@SuppressWarnings("all")
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;
    @Override
    public void addRole(Role role) {
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.insert(role);
    }

    @Override
    public Role getById(Integer id) {
        return roleMapper.selectById(id);
    }

    @Override
    public void update(Role role) {
        role.setUpdateTime(LocalDateTime.now());
        roleMapper.update(role);
    }

    @Override
    public void deleteById(Integer id) {
        roleMapper.deleteById(id);
    }

    @Override
    public PageResult<Role> page(String name, Integer page, Integer pageSize) {
        Integer total = roleMapper.count(name);
        Integer offset = (page-1)*pageSize;
        List<Role> rows =roleMapper.selectByPage(name,offset,pageSize);
        return PageResult.<Role>builder().total(total).rows(rows).build();
    }

    @Override
    public List<Role> selectAll() {
        return roleMapper.selectAll();
    }
}
