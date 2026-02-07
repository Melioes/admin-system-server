package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface RoleMenuMapper {
    // 1. 删除某角色下的所有菜单权限
    int deleteByRoleId(Integer roleId);

    // 2. 批量插入权限
    int insertBatch(@Param("roleId") Integer roleId, @Param("menuIds") List<Integer> menuIds);

    // 3. 查询某角色拥有的菜单ID集合
    List<Integer> selectMenuIdsByRoleId(Integer roleId);

    // 4. 删除角色时，也要把中间表的数据删掉，防止垃圾数据
    int deleteRoleMenus(Integer roleId);
}