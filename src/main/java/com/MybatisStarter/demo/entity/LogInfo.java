package com.MybatisStarter.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author WilliamsLi
 */
@TableName("log_info")
@Data
@Schema(description = "日志信息")
public class LogInfo {

    @TableId(type = IdType.AUTO)
    @Schema(description = "日志ID", example = "1")
    private int id;

    @Schema(description = "日志类型")
    private String type;

    @Schema(description = "接口返回状态码")
    private int responseCode;

    @Schema(description = "请求时间")
    private Date operateTime;

    @Schema(description = "消耗时间")
    private Long spendTime;

    @Schema(description = "url")
    private String url;

    @Schema(description = "请求体")
    private String body;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "查询参数")
    private String query;

    @Schema(description = "异常信息")
    private String exception;


}
