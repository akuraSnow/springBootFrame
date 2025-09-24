package com.MybatisStarter.demo.controller;

import com.MybatisStarter.demo.annotation.UseAop;
import com.MybatisStarter.demo.entity.UserEntity;
import com.MybatisStarter.demo.entity.UserEntity2;
import com.MybatisStarter.demo.service.impl.User2ServiceImpl;
import com.MybatisStarter.demo.service.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author WilliamsLi
 */
@RestController
@RequestMapping("/users")
@Tag(name = "用户管理", description = "用户相关的操作接口")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @Autowired
    private User2ServiceImpl user2ServiceImpl;

    @UseAop
    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取用户信息", description = "提供用户ID，获取对应的用户信息")
    public UserEntity getUserById(@Parameter(description = "用户ID") @PathVariable Integer id) {
        return userServiceImpl.getlist(String.valueOf(id));
    }

    @GetMapping("/name")
    @Operation(summary = "根据姓名获取用户信息", description = "提供用户姓名，获取对��的用户信息")
    public UserEntity getlistByName(@Parameter(description = "用户姓名") @RequestParam(required = false) String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name parameter is required and cannot be empty");
        }
        return userServiceImpl.getlistByNane(name);
    }

    @GetMapping("/age/{age}")
    @Operation(summary = "根据年龄获取用户列表", description = "提供年龄，获取对应年龄的用户列表")
    public List<UserEntity> getUserByAge(@Parameter(description = "用户年龄") @PathVariable Integer age) {
        return userServiceImpl.getUserByAge(age);
    }

    @GetMapping("/slave/name")
    @Operation(summary = "从从库根据姓名获取用户信息", description = "从从库中根据姓名获取用户信息")
    public UserEntity2 getUserFromSlave(@Parameter(description = "用户姓名") @RequestParam(required = false) String name) {
        return user2ServiceImpl.getlistByNane(name);
    }

    @PostMapping("/sendVerifyCode")
    @Operation(summary = "发送验证码", description = "发送验证码到指定的手机号")
    public String sendVerifyCode(@Parameter(description = "手机号") @RequestParam String phone) {
        // 这里可以添加发送验证码的逻辑
        return userServiceImpl.sendVerifyCode(phone);
    }
}
