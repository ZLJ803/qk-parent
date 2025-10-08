package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.entity.User;

/**
 * @author ZLJ
 * @date 2025/10/7 18:14
 * @Description
 */
public interface UserService {




    void add(User user);

    PageResult<UserDO> list(UserDTO dto);
}
