package com.qk.management.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * @author ZLJ
 * @date 2025/10/8 15:11
 * @Description
 */
@Slf4j
@RestController
public class FileHandleController {
    @PostMapping("/upload")
    public String upload(String username,Integer age,MultipartFile file) throws IOException {
        log.info("用户名：{}，年龄：{}，上传文件：{}",username,age,file.getOriginalFilename());
        file.transferTo(new File("D:\\upload\\"+file.getOriginalFilename()));
        return "上传成功";
    }
}
