package com.qk.management.task;

import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/**
 * @author ZLJ
 * @date 2025/10/11 17:31
 * @Description
 */
public class SpringTaskTests {
    public static void main(String[] args) throws InterruptedException {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                System.out.println("当前时间："+ LocalDateTime.now());
                System.out.println("任务执行中...");
            }
        };
        timer.schedule(task,0 ,3000);
        //TimeUnit.HOURS.sleep(1);
    }
}
