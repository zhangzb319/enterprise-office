package com.zhang.backend.department.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhang.backend.department.entity.Department;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DepartmentMapper extends BaseMapper<Department> {
}
