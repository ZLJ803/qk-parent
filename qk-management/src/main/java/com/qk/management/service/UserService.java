package com.qk.management.service;

import com.qk.common.PageResult;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.dto.user.UserLoginDTO;
import com.qk.entity.User;
import com.qk.vo.user.UserLoginVO;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/10/7 18:14
 * @Description
 */
@SuppressWarnings("all")
public interface UserService {


    UserLoginVO login(UserLoginDTO userLoginDTO);

    List<UserDO> getByDept(Integer deptId);

    List<UserDO> listByRole(String roleLabel);

    List<UserDO> selectAll();

    //void deleteById(Integer id);

    void update(User user);

    UserDO getById(Integer id);

    void add(User user);

    PageResult<UserDO> list(UserDTO dto);

    void deleteBatch(List<Integer> ids);
}
