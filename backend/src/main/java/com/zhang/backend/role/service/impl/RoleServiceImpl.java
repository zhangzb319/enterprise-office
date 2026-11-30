package com.zhang.backend.role.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.zhang.backend.role.entity.Role;
import com.zhang.backend.role.mapper.RoleMapper;
import com.zhang.backend.role.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    private final RoleMapper roleMapper;

    
}
