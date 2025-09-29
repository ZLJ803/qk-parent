package com.qk.management.mapper;

import com.qk.entity.Dept;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

/**
 *@author ZLJ
 *@date 2025/9/29 10:33
 *@Description
 */
@Mapper
@SuppressWarnings("all")
public interface DeptMapper {
    @Insert("insert into dept (name,status,create_time,update_time) values (#{name},#{status},#{createTime},#{updateTime})")
    void insert(Dept dept);
}
