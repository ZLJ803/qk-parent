package com.qk.management.controller;

import com.qk.common.Result;
import com.qk.dto.clue.ClueDTO;
import com.qk.management.service.ClueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ZLJ
 * @date 2025/10/13 16:55
 * @Description
 */
@Slf4j
@RestController
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;

    @PostMapping
    public Result addClue(@RequestBody ClueDTO clueDTO){
        clueService.addClue(clueDTO);
        return Result.success();

    }
}
