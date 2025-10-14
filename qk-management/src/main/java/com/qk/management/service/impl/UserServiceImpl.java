package com.qk.management.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.qk.common.PageResult;
import com.qk.common.enums.ParamEnum;
import com.qk.common.exception.CommonException;
import com.qk.common.util.JwtUtil;
import com.qk.domain.user.UserDO;
import com.qk.dto.user.UserDTO;
import com.qk.dto.user.UserLoginDTO;
import com.qk.entity.Role;
import com.qk.entity.User;
import com.qk.management.mapper.RoleMapper;
import com.qk.management.mapper.UserMapper;
import com.qk.management.service.UserService;
import com.qk.vo.user.UserLoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author ZLJ
 * @date 2025/10/7 18:15
 * @Description
 */
@Service
@SuppressWarnings("all")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RoleMapper roleMapper;

    private static final String DEFAULT_PASSWORD_SUFIX = "123";
    private static final Integer USER_STATUS_NORMAL = 1;
    private static final Integer USER_STATUS_UNNORMAL = 0;


    @Override
    public UserLoginVO login(UserLoginDTO dto) {
        boolean hasNull = BeanUtil.hasNullField(dto);
        if(hasNull){
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
        }
        User dbUser =userMapper.selectByUsername(dto.getUsername());
        if (Objects.isNull(dbUser)) {
            CommonException.throwCommonException(ParamEnum.LOGIN_USER_NOT_EXIST);
        }
        if(ObjectUtil.equal(dbUser.getStatus(),USER_STATUS_UNNORMAL)){
            CommonException.throwCommonException(ParamEnum.LOGIN_USER_STATUS_ERROR);
        }
        String userPassword=DigestUtils.md5DigestAsHex(dto.getPassword().getBytes());
        String encodedPassword = dbUser.getPassword();
        boolean isChecked = ObjectUtil.equal(userPassword, encodedPassword);
        if(!isChecked){
            CommonException.throwCommonException(ParamEnum.LOGIN_PASSWOED_ERROR);
        }
        Role role = roleMapper.selectById(dbUser.getRoleId());
        Map<String,Object> claims=new HashMap<>();
        claims.put("id",dbUser.getId());
        claims.put("username",dbUser.getUsername());
        return UserLoginVO.builder()
                .id(dbUser.getId())
                .username(dbUser.getUsername())
                .name(dbUser.getName())
                .image(dbUser.getImage())
                .roleLabel(role.getLabel())
                .token(JwtUtil.generateToken(claims))
                .build();
    }

    @Override
    public List<UserDO> getByDept(Integer deptId) {
        return userMapper.getByDept(deptId);
    }

    @Override
    public List<UserDO> listByRole(String roleLabel) {
        return userMapper.listByRole(roleLabel);
    }

    @Override
    public List<UserDO> selectAll() {
        return userMapper.selectAll();
    }

    /*@Override
    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }*/

    @Override
    public void update(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userMapper.update(user);
    }

    @Override
    public UserDO getById(Integer id) {
        return userMapper.getById(id);
    }

    @Override
    public void add( User user) {
        boolean hasNull = BeanUtil.hasNullField(user, "id", "password", "roleId", "deptId", "image", "remark", "updateTime", "createTime");
        if(hasNull){
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
        }
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        String rawPassword = new StringBuilder(user.getUsername()).append(DEFAULT_PASSWORD_SUFIX).toString();
        String encodedPassword = DigestUtils.md5DigestAsHex(rawPassword.getBytes());
        user.setPassword(encodedPassword);
        userMapper.insert(user);
    }
    @Override
    public PageResult<UserDO> list(UserDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        List<UserDO> result = userMapper.selectByPage(dto);
        Page<UserDO> page = (Page<UserDO>)  result;
        return PageResult.<UserDO>builder()
                .total(Long.valueOf(page.getTotal()).intValue())
                .rows(page.getResult())
                .build();
    }

    @Override
    public void deleteBatch(List<Integer> ids) {
        boolean isNotEmpty = CollectionUtil.isNotEmpty(ids);
        if(!isNotEmpty){
            CommonException.throwCommonException(ParamEnum.PARAM_ERROR);
        }
        userMapper.deleteBatch(ids);
    }
}
