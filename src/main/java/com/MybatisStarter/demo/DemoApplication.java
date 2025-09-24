package com.MybatisStarter.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 主应用程序类
 * @author WilliamsLi
 */
@SpringBootApplication
@MapperScan("com.MybatisStarter.demo.dao")
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("应用启动成功！");
        System.out.println("Swagger文档地址: http://localhost:8080/doc.html");
        System.out.println("API文档地址: http://localhost:8080/swagger-ui.html");
    }
}
