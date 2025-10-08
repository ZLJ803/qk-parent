package com.qk.management.mapper;

import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/7 18:16
 * @Description
 */
@Mapper
public interface UserMapper {


    void insert(User user);

    List<UserDO> selectByPage(UserDTO dto);
}
