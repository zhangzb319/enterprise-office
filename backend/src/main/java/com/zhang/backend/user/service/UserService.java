package com.zhang.backend.user.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.zhang.backend.user.dto.UserLoginDTO;
import com.zhang.backend.user.dto.UserRegisterDTO;
import com.zhang.backend.user.entity.User;
import com.zhang.backend.user.vo.UserVO;

public interface UserService extends IService<User> {

    UserVO register(UserRegisterDTO userRegisterDTO);

    UserVO login(UserLoginDTO userLoginDTO);
}
