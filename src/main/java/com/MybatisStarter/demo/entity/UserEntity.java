package com.MybatisStarter.demo.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户实体类
 * @author WilliamsLi
 */
@Data
@TableName("student")
@Schema(description = "用户实体")
public class UserEntity {

    @TableId
    @Schema(description = "用户ID", example = "1")
    private Integer id;

    @Schema(description = "用户姓名", example = "张三")
    private String name;

    @Schema(description = "用户邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "用户年龄", example = "25")
    private Integer age;
}
