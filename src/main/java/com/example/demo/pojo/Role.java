package com.example.demo.pojo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class Role {
    private Integer id;
    @NotBlank(message = "角色名称不能为空")
    // 角色名称，如：总经理、超级管理员
    private String name;
    @NotBlank(message = "角色编码不能为空")
    // 唯一编码，程序里用来判断权限的，如：admin, manager
    private String code;

    // 描述信息
    @Size(max = 255, message = "描述信息长度不能超过255个字符")
    private String description;
}