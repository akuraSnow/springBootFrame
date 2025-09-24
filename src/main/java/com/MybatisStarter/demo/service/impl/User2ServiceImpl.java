package com.MybatisStarter.demo.service.impl;

import com.MybatisStarter.demo.dao.UserMapper2;
import com.MybatisStarter.demo.entity.UserEntity2;
import com.MybatisStarter.demo.service.UserService2;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类2 (从库)
 * @author WilliamsLi
 */
@Service
public class User2ServiceImpl implements UserService2 {

    @Autowired
    private UserMapper2 userMapper2;

    @Override
    public UserEntity2 getlistByNane(String name) {
        QueryWrapper<UserEntity2> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name);
        return userMapper2.selectList(queryWrapper).stream().findFirst().orElse(null);
    }
}
