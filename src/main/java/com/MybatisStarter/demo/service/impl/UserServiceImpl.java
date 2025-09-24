package com.MybatisStarter.demo.service.impl;

import com.MybatisStarter.demo.component.redis.RedisMediator;
import com.MybatisStarter.demo.dao.UserMapper;
import com.MybatisStarter.demo.entity.UserEntity;
import com.MybatisStarter.demo.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 * @author WilliamsLi
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisMediator redis;

    @Override
    public UserEntity getlist(String id) {
        return userMapper.selectById(id);
    }

    @Override
    public UserEntity getlistByNane(String name) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name);
        return userMapper.selectOne(queryWrapper);
    }

    @Override
    public List<UserEntity> getUserByAge(Integer age) {
        return userMapper.selectByAge(age);
    }

    @Override
    public String sendVerifyCode(String phoneNum) {


        String phoneKey =  phoneNum + "_count";
        String codeKey =  phoneNum + "_code";

        String  count = redis.get(phoneKey);

        redis.set(phoneKey, "1", 60L);

        String code = generateCode();
        redis.set(codeKey, code, 300L);


        return "Verification code sent to " + phoneNum;
    }


    public String generateCode() {
        int code = (int)(Math.random() * 9000) + 1000;
        return String.valueOf(code);
    }
}
