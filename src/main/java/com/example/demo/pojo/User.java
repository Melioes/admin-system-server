package com.example.demo.pojo;

import javax.validation.constraints.*;
import lombok.Data;

@Data
public class User {
    private Integer id;

    // 💡 限制1：不能为空且去掉空格后长度至少为2
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度需在2-20之间")
    private String username;

    // 💡 限制2：必须选择性别
//    @NotBlank(message = "请选择性别")
    private String gender;

    // 💡 限制3：年龄必须在合理区间
//    @NotNull(message = "年龄不能为空")
    @Min(value = 1, message = "年龄最小为1岁")
    @Max(value = 120, message = "年龄最大为120岁")
    private Integer age;

    private String password;
}