package com.MybatisStarter.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.mybatis.spring.annotation.MapperScan;

/**
 * 测试专用的应用程序类，排除Redis相关组件
 * @author WilliamsLi
 */
@SpringBootApplication
@MapperScan("com.MybatisStarter.demo.dao")
@ComponentScan(
    basePackages = "com.MybatisStarter.demo",
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.REGEX,
        pattern = "com\\.MybatisStarter\\.demo\\.component\\.redis\\..*|com\\.MybatisStarter\\.demo\\.config\\.RedisConfig"
    )
)
public class TestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestApplication.class, args);
    }
}
