package com.qk.management.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.PageDTO;
import com.qk.entity.Clue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/13 17:02
 * @Description
 */
@SpringBootTest
public class ClueServiceTests {
    @Autowired
    private ClueService clueService;

    @Test
    public void contextLoad(){
        PageDTO<Clue> pageResult = clueService.page(new PageDTO<>(1,2));
        List<Clue> rows = pageResult.getRecords();
        for (Clue row : rows) {
            System.out.println(row);
        }

    }
}
