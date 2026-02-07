package com.example.demo.mapper;

import com.example.demo.pojo.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RoleMapper {
    List<Role> selectAll();

    int insert(Role role);

    int update(Role role);

    int delete(Integer id);

    // 💡 这是一个好习惯：新增前检查 code 是否重复
//    int countByCode(String code);
    int countByCode(@Param("code") String code);
}