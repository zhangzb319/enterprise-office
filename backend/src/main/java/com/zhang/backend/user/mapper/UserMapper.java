package com.zhang.backend.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhang.backend.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT nextval('app.seq_employee_no')")
    Long nextEmployeeSeq();

    @Select("SELECT EXISTS(SELECT 1 FROM app.users WHERE left(employee_no, 5) = #{prefix})")
    boolean existsEmployeePrefix(String prefix);
}
