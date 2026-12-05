package com.zhang.backend.user.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.zhang.backend.common.exception.BusinessException;
import com.zhang.backend.common.result.ResultCode;
import com.zhang.backend.security.model.LoginUser;
import com.zhang.backend.user.dto.UserLoginDTO;
import com.zhang.backend.user.dto.UserRegisterDTO;
import com.zhang.backend.user.entity.User;
import com.zhang.backend.user.mapper.UserMapper;
import com.zhang.backend.user.service.UserService;
import com.zhang.backend.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    private String generateEmployeeNo() {

        for (int i = 0; i < 20; i++) {

            String prefix = String.valueOf(ThreadLocalRandom.current().nextInt(10000, 100000));

            if (!userMapper.existsEmployeePrefix(prefix)) {
                return prefix + String.format("%03d", userMapper.nextEmployeeSeq());
            }

        }
        throw new BusinessException(ResultCode.INTERNAL_ERROR, "默认工号生成繁忙，请重试");
    }

    @Override
    public UserVO register(UserRegisterDTO userRegisterDTO){

        boolean usernameExists = userMapper.exists(
                Wrappers.lambdaQuery(User.class)
                        .eq(User::getUsername, userRegisterDTO.getUsername())
        );

        if (usernameExists) {
            throw new BusinessException(ResultCode.CONFLICT, "用户名已存在");
        }

        String passwordHash = passwordEncoder.encode(userRegisterDTO.getPassword());

        User newUser = new User();

        newUser.setUsername(userRegisterDTO.getUsername().trim());

        newUser.setPasswordHash(passwordHash);

        if (StringUtils.hasText(userRegisterDTO.getRealName())) {
            newUser.setRealName(userRegisterDTO.getRealName().trim());
        }

        if (StringUtils.hasText(userRegisterDTO.getEmail())) {
            String email = userRegisterDTO.getEmail().trim();

            boolean emailExists = userMapper.exists(
                    Wrappers.lambdaQuery(User.class)
                            .eq(User::getEmail, email)
            );

            if (emailExists) {
                throw new BusinessException(ResultCode.CONFLICT, "所填邮箱已被使用");
            }

            newUser.setEmail(email);
        }
        newUser.setEmployeeNo(generateEmployeeNo());

        userMapper.insert(newUser);

        User savedUser = userMapper.selectById(newUser.getId());

        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(savedUser, userVO);
        userVO.setRoles(List.of());

        return userVO;
    }

    @Override
    public UserVO login(UserLoginDTO userLoginDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userLoginDTO.getUsername().trim(),
                        userLoginDTO.getPassword()
                )
        );

        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        User user = loginUser.getUser();


    }
}
