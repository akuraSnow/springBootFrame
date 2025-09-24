package com.MybatisStarter.demo.enums;

/**
 * @author WilliamsLi
 */

public enum LogTypeEnum {

    LOG_TYPE_QUERY("查询"),
    LOG_TYPE_ADD("新增"),
    LOG_TYPE_UPDATE("修改"),
    LOG_TYPE_DELETE("删除"),
    LOG_TYPE_OTHER("其他");

    private final String value;

    LogTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
