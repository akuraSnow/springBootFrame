package com.MybatisStarter.demo.annotation;


import com.MybatisStarter.demo.enums.LogTypeEnum;

import java.lang.annotation.*;

/**
 * @author WilliamsLi
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SysLog {

    String operation() default "";

    LogTypeEnum logType() default LogTypeEnum.LOG_TYPE_OTHER;
}
