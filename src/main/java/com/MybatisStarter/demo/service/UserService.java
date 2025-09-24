package com.MybatisStarter.demo.service;

import com.MybatisStarter.demo.entity.UserEntity;
import java.util.List;

/**
 * 用户服务接口
 * @author WilliamsLi
 */
public interface UserService {

    /**
     * 根据ID获取用户信息
     */
    UserEntity getlist(String id);

    /**
     * 根据姓名获取用户信息
     */
    UserEntity getlistByNane(String name);

    /**
     * 根据年龄获取用户列表
     */
    List<UserEntity> getUserByAge(Integer age);

    String sendVerifyCode(String phoneNum);
}
