package com.MybatisStarter.demo.common;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * @author WilliamsLi
 */
public class BaseResponse<T> {
    @Getter
    @Setter
    private int code;

    @Getter
    @Setter
    private String msg;

    @Getter
    @Setter
    private T data;

    public BaseResponse() {}

    public BaseResponse(int code, String message, T data) {
        this.code = code;
        this.msg = message;
        this.data = data;
    }

    public static BaseResponse<?> success() {
        return new BaseResponse<>(200, "操作成功", null);
    }
}