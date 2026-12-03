package com.zhang.backend.user.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.zhang.backend.common.exception.BusinessException;
import com.zhang.backend.common.result.ResultCode;
import com.zhang.backend.user.dto.UserLoginDTO;
import com.zhang.backend.user.dto.UserRegisterDTO;
import com.zhang.backend.user.entity.User;
import com.zhang.backend.user.mapper.UserMapper;
import com.zhang.backend.user.service.UserService;
import com.zhang.backend.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;

    @Override
    public UserVO register(UserRegisterDTO userRegisterDTO){
        boolean usernameExists = this.lambdaQuery()
                .eq(User::getUsername, userRegisterDTO.getUsername())
                .exists();

        if (usernameExists) {
            throw new BusinessException(ResultCode.CONFLICT, "用户名已存在");
        }


    }

    @Override
    public UserVO login(UserLoginDTO userLoginDTO) {

    }
}
