package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.entity.Activity;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/9 14:46
 * @Description
 */
@SuppressWarnings("all")
public interface ActivityService {



    List<Activity> getByType(Integer type);

    Activity getById(Integer id);

    void update(Activity activity);

    void addActivity(Activity activity);

    void deleteById(Integer id);

    PageResult<Activity> page(Integer channel, Integer type, Integer status, Integer page, Integer pageSize);
}
