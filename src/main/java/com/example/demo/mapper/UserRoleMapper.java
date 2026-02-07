package com.example.demo.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRoleMapper {
    @Select("SELECT role_id FROM sys_user_role WHERE user_id = #{userId}")
    List<Integer> getRoleIdsByUserId(Integer userId);

    /**
     * 删除用户的旧角色
     */
    @Delete("DELETE FROM sys_user_role WHERE user_id = #{userId}")
    void deleteByUserId(Integer userId);

    /**
     * 插入用户的新角色
     */
    @Insert("INSERT INTO sys_user_role (user_id, role_id) VALUES (#{userId}, #{roleId})")
    // 💡 建议加上 @Param 明确指定参数名，防止 MyBatis 匹配失败
    void insertUserRole(@Param("userId") Integer userId, @Param("roleId") Integer roleId);

}