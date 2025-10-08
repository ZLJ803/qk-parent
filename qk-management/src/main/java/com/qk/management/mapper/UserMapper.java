package com.qk.management.mapper;

import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/7 18:16
 * @Description
 */
@Mapper
public interface UserMapper {
    List<UserDO> selectByPage(UserDTO dto);
}
