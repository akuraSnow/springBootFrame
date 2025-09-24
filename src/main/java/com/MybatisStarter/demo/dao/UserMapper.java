package com.MybatisStarter.demo.dao;

import com.MybatisStarter.demo.entity.UserEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 用户 Mapper 接口
 * @author WilliamsLi
 */
@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {
    
    /**
     * 根据年龄查询用户列表
     */
    @Select("SELECT id, name, email, age FROM student WHERE age = #{age}")
    List<UserEntity> selectByAge(Integer age);

    UserEntity getUserByName(String name);
}
