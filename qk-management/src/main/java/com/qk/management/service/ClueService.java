package com.qk.management.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.qk.common.PageResult;
import com.qk.domain.clue.ClueDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.UpdateClueInfoDTO;
import com.qk.entity.Clue;
import com.qk.vo.clue.ClueVO;

/**
 * @author ZLJ
 * @date 2025/10/13 16:56
 * @Description
 */
public interface ClueService extends IService<Clue> {

    void toBusiness(Integer id);

    void updateClueInfoById(UpdateClueInfoDTO dto);

    ClueVO getClueInfoById(Integer id);

    PageResult<ClueDO> clueList(ClueListDTO dto);

    void addClue(ClueDTO clueDTO);
}
