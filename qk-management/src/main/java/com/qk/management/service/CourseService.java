package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Course;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/9 10:54
 * @Description
 */
@SuppressWarnings("all")
public interface CourseService {


    void deleteById(Integer id);

    void getBySubject(Integer subject);

    List<Course> selectAll();

    void update(Course course);

    void addCourse(Course course);

    Course getById(Integer id);

    PageResult<Course> page(String name, Integer subject, String target, Integer page, Integer pageSize);
}
