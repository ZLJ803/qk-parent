package com.qk.management.task;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author ZLJ
 * @date 2025/10/11 17:38
 * @Description
 */
@Component
public class MyTask {
    @Scheduled(cron = "* * * * * ?")
    public void clean(){
        System.out.println("定时任务开始执行");
    }
}
