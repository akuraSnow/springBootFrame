package com.MybatisStarter.demo.component.redis;


import io.micrometer.common.util.StringUtils;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * @author WilliamsLi
 */
@Slf4j
@Component
public class RedisMediator {


    @Resource
    private StringRedisTemplate stringRedisTemplate;

    // 使用秒为单位，避免ms后缀解析问题
    @Value("${spring.data.redis.login-timeout:3600}")
    private Long loginTimeout;

    public void setValue(String key, String value) {

        set(key, value, loginTimeout);
    }

    public void set(String key, String value, Long timeout) {
        this.checkKey(key);
        stringRedisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
    }

    public String get(String key) {
        this.checkKey(key);
       return stringRedisTemplate.opsForValue().get(key);
    }

    public void delete(String key) {
        this.checkKey(key);
        stringRedisTemplate.delete(key);
    }

    public Boolean expire(String key, Long time) {
        this.checkKey(key);
        return stringRedisTemplate.expire(key, time, TimeUnit.SECONDS);
    }


    private void checkKey(String key) {
        if (StringUtils.isBlank(key)) {
            throw new IllegalArgumentException("Redis key must not be null or empty");
        }
    }
}
