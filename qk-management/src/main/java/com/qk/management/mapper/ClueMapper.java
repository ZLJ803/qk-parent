package com.qk.management.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qk.domain.clue.ClueDO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.entity.Clue;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/13 17:07
 * @Description
 */
@Mapper
public interface ClueMapper extends BaseMapper<Clue> {

    List<ClueDO> selectByPage(ClueListDTO dto);
}