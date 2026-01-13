package com.wang.sql.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wang.sql.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
