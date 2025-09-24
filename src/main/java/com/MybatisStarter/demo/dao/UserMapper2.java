package com.MybatisStarter.demo.dao;

import com.MybatisStarter.demo.entity.UserEntity2;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 用户 Mapper2 接口 (从库)
 * @author WilliamsLi
 */
@Mapper
@DS("slave1")
public interface UserMapper2 extends BaseMapper<UserEntity2> {

    @Select("SELECT * FROM family WHERE name = #{name}")
    UserEntity2 getUserByName(String name);
}
