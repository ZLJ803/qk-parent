package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;

/**
 * @author ZLJ
 * @date 2025/10/7 18:14
 * @Description
 */
public interface UserService {






    PageResult<UserDO> list(UserDTO dto);
}
