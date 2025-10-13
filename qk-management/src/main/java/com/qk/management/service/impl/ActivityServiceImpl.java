package com.qk.management.service.impl;

import com.qk.common.PageResult;
import com.qk.entity.Activity;
import com.qk.management.mapper.ActivityMapper;
import com.qk.management.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/9 14:47
 * @Description
 */
@Service
@SuppressWarnings("all")
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private ActivityMapper activityMapper;


    @Override
    public List<Activity> getByType(Integer type) {
        return activityMapper.getByType(type);
    }

    @Override
    public Activity getById(Integer id) {
        Activity activity = activityMapper.getById(id);
        return activity;
    }

    @Override
    public void update(Activity activity) {
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.update(activity);
    }

    @Override
    public void addActivity(Activity activity) {
        activity.setCreateTime(LocalDateTime.now());
        activity.setUpdateTime(LocalDateTime.now());
        activityMapper.insert(activity);
    }

    @Override
    public void deleteById(Integer id) {
        activityMapper.deleteById(id);
    }

    @Override
    public PageResult<Activity> page(Integer channel, Integer type, Integer status, Integer page, Integer pageSize) {
        Integer total = activityMapper.count(channel,type,status);
        Integer offset = (page-1)*pageSize;
        List<Activity> rows = activityMapper.selectByPage(channel,type,status,offset,pageSize);
        return PageResult.<Activity>builder().total(total).rows(rows).build();
    }
}
