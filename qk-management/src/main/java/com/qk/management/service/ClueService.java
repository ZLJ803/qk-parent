package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.dto.clue.ClueDTO;
import com.qk.entity.Clue;

/**
 * @author ZLJ
 * @date 2025/10/13 16:56
 * @Description
 */
public interface ClueService extends IService<Clue> {

    void addClue(ClueDTO clueDTO);
}
