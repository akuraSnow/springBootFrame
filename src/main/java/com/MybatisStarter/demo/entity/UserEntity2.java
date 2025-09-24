package com.MybatisStarter.demo.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户实体类2 (从库)
 * @author WilliamsLi
 */
@Data
@TableName("family")
@Schema(description = "用户实体2")
public class UserEntity2 {

    @TableId
    @Schema(description = "用户ID", example = "1")
    private Integer id;

    @Schema(description = "用户姓名", example = "李四")
    private String name;

    @Schema(description = "用户邮箱", example = "lisi@example.com")
    private String email;

    @Schema(description = "用户年龄", example = "30")
    private Integer age;
}
