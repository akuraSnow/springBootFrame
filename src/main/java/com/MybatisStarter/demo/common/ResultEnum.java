package com.MybatisStarter.demo.common;

/**
 * 结果枚举类
 * @author WilliamsLi
 */
public enum ResultEnum {

    SUCCESS("200", "操作成功"),
    ERROR("500", "系统异常"),
    PARAM_ERROR("400", "参数错误"),
    NOT_FOUND("404", "资源未找到"),
    UNAUTHORIZED("401", "未授权"),
    FORBIDDEN("403", "禁止访问");

    private final String key;
    private final String value;

    ResultEnum(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }
}
