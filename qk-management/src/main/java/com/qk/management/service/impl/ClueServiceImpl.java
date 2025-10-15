package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.common.constant.BusinessStatusConstants;
import com.qk.common.constant.ClueStatusConstants;
import com.qk.common.constant.ClueTrackRecordType;
import com.qk.common.enums.ParamEnum;
import com.qk.common.exception.CommonException;
import com.qk.common.util.CurrentUserContextHolders;
import com.qk.domain.clue.ClueDO;
import com.qk.domain.user.UserDO;
import com.qk.dto.clue.ClueDTO;
import com.qk.dto.clue.ClueListDTO;
import com.qk.dto.clue.UpdateClueInfoDTO;
import com.qk.entity.Business;
import com.qk.entity.Clue;
import com.qk.entity.ClueTrackRecord;
import com.qk.entity.User;
import com.qk.management.mapper.BusinessMapper;
import com.qk.management.mapper.ClueMapper;
import com.qk.management.mapper.ClueTrackRecordMapper;
import com.qk.management.mapper.UserMapper;
import com.qk.management.service.ClueService;
import com.qk.vo.clue.ClueVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


/**
 * @author ZLJ
 * @date 2025/10/13 16:56
 * @Description
 */
@Slf4j
@Service
public class ClueServiceImpl extends ServiceImpl<ClueMapper, Clue> implements ClueService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ClueTrackRecordMapper clueTrackRecordMapper;
    @Autowired
    private BusinessMapper businessMapper;

    @Transactional
    @Override
    public void toBusiness(Integer id) {
        Clue clue = this.baseMapper.selectById(id);
        clue.setStatus(ClueStatusConstants.CONVERT_TO_BUSINESS);
        clue.setUpdateTime(LocalDateTime.now());
        this.baseMapper.updateById(clue);
        Business business = BeanUtil.copyProperties(clue, Business.class);
        business.setId(null);
        business.setCreateTime(LocalDateTime.now());
        business.setUpdateTime(LocalDateTime.now());
        business.setNextTime(null);
        business.setUserId(null);
        business.setStatus(BusinessStatusConstants.WAIT_ALLOCATION);
        business.setClueId(id);
        this.businessMapper.insert(business);
    }

    @Transactional
    @Override
    public void updateClueInfoById(UpdateClueInfoDTO dto) {
        log.info("=========================Service 中 方法updateClueInfoById 处理线程名称是：{}",Thread.currentThread().getName());
        // 1. 获取线索信息 更新线索表 clue表
        // 1.1 将dto 中属于clue表 信息拷贝过来
        Clue clue = BeanUtil.copyProperties(dto, Clue.class);
        // 1.2 补全更新时间
        clue.setUpdateTime(LocalDateTime.now());
        // 1.3 处理状态 如果线索第一次被跟进状态2待跟进 需要改成3跟进中
        if (dto.getStatus() == ClueStatusConstants.WAIT_FOLLOW_UP) {
            clue.setStatus(ClueStatusConstants.FOLLOW_UP);
        }
        // 1.4 更新clue表数据
        this.baseMapper.updateById(clue);
        // 2. 获取跟进记录信息 信息插入线索记录表 clue_track_record表
        ClueTrackRecord clueTrackRecord = BeanUtil.copyProperties(dto, ClueTrackRecord.class);
        // 2.1 补全创建时间
        clueTrackRecord.setCreateTime(LocalDateTime.now());
        // 2.2 将id置为 null
        clueTrackRecord.setId(null);
        // 2.3 设置当前线索跟进记录的 线索id
        clueTrackRecord.setClueId(clue.getId());
        // 2.4 设置线索跟进记录状态默认正常跟进 1正常跟进
        clueTrackRecord.setType(ClueTrackRecordType.NORMAL);
        // TODO 设置跟进用户id当前用户，此时当前用户的id还在拦截器中
        clueTrackRecord.setUserId(CurrentUserContextHolders.get());
        // 2.4 插入数据到 clue_track_record表
        this.clueTrackRecordMapper.insert(clueTrackRecord);
    }

    @Override
    public ClueVO getClueInfoById(Integer id) {
        Clue clue = this.baseMapper.selectById(id);
        Integer userId = clue.getUserId();
        User user = userMapper.selectById(userId);
        List<ClueTrackRecord> clueTrackRecords = clueTrackRecordMapper.selectList(Wrappers.lambdaQuery(ClueTrackRecord.class)
                .in(ClueTrackRecord::getClueId, id)
        );
        ClueVO clueVO = BeanUtil.copyProperties(clue, ClueVO.class);
        List<ClueVO.ClueTrackRecordVO> list = clueTrackRecords.stream().map(item -> {
            ClueVO.ClueTrackRecordVO vo = BeanUtil.copyProperties(item, ClueVO.ClueTrackRecordVO.class);
            vo.setAssignName(user.getName());
            return vo;
        }).toList();
        clueVO.setTrackRecords( list);
        return clueVO;
    }

    @Override
    public PageResult<ClueDO> clueList(ClueListDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        List<ClueDO> list = this.baseMapper.selectByPage(dto);
        Page page = (Page) list;
        return PageResult.<ClueDO>builder()
                .total(Long.valueOf(page.getTotal()).intValue())
                .rows(page.getResult())
                .build();

    }

    @Override
    public void addClue(ClueDTO clueDTO) {
        if (ObjectUtil.isEmpty(clueDTO.getPhone()) || ObjectUtil.isEmpty(clueDTO.getChannel())) {
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
        }
        Clue clue = BeanUtil.copyProperties(clueDTO, Clue.class);
        clue.setCreateTime(LocalDateTime.now());
        clue.setUpdateTime(LocalDateTime.now());
        clue.setStatus(ClueStatusConstants.WAIT_ALLOCATION);
        this.baseMapper.insert(clue);
    }
}
