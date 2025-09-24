package com.MybatisStarter.demo.service;

import com.MybatisStarter.demo.entity.UserEntity2;

/**
 * 用户服务接口2 (从库)
 * @author WilliamsLi
 */
public interface UserService2 {

    /**
     * 根据姓名获取用户信息
     */
    UserEntity2 getlistByNane(String name);
}
