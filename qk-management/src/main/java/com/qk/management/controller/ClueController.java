package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.domain.clue.ClueDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.management.service.ClueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author ZLJ
 * @date 2025/10/13 16:55
 * @Description
 */
@Slf4j
@RestController
@SuppressWarnings("all")
@RequestMapping("/clues")
public class ClueController {
    @Autowired
    private ClueService clueService;

    @GetMapping
    public Result list(ClueListDTO dto){
        PageResult<ClueDO> result=clueService.clueList(dto);
        return Result.success(result);
    }

    @PostMapping
    public Result addClue(@RequestBody ClueDTO clueDTO){
        clueService.addClue(clueDTO);
        return Result.success();

    }
}
