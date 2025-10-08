package com.qk.management.mapper;

import com.qk.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 *@author ZLJ
 *@date 2025/9/29 10:33
 *@Description
 */
@Mapper
@SuppressWarnings("all")
public interface DeptMapper {

    //@Update("update dept set name = #{name},status = #{status},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);

    @Insert("insert into dept (name,status,create_time,update_time) values (#{name},#{status},#{createTime},#{updateTime})")
    void insert(Dept dept);

    Integer count(
            @Param("name") String name,
            @Param("status") Integer status);

    List<Dept> selectByPage(
            @Param("name") String name,
            @Param("status") Integer status,
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize);

    @Select("select * from dept where id = #{id}")
    Dept selectById(Integer id);

    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from dept")
    List<Dept> selectAll();
}
