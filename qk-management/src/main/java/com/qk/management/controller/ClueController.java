package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.common.constant.ClueStatusConstants;
import com.qk.domain.clue.ClueDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.UpdateClueInfoDTO;
import com.qk.management.service.ClueService;
import com.qk.vo.clue.ClueVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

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


    @PutMapping("toBusiness/{id}")
    public Result toBusiness(@PathVariable Integer id) {
        clueService.toBusiness(id);
        return Result.success();
    }

    @PutMapping
    public Result updateClueInfoById(@RequestBody UpdateClueInfoDTO dto) {
        // TODO 验证每一个请求都会开辟一条线程池中线程处理
        log.info("=========================Controller 中 方法updateClueInfoById 处理线程名称是：{}",Thread.currentThread().getName());
        clueService.updateClueInfoById(dto);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getClueInfoById(@PathVariable("id") Integer id){
        ClueVO clueVO = clueService.getClueInfoById(id);
        return Result.success(clueVO);
    }

    @PutMapping("/assign/{clueId}/{userId}")
    public Result updateClueById(@PathVariable("clueId") Integer clueId,@PathVariable("userId") Integer userId){
        clueService.updateById(ClueDO.builder()
                .id(clueId)
                .userId(userId)
                .updateTime(LocalDateTime.now())
                .status(ClueStatusConstants.WAIT_FOLLOW_UP)
                .build());
        return Result.success();
    }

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
