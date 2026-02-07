package com.example.demo.service;

import com.example.demo.pojo.Role;
import java.util.List;

public interface RoleService {
    // 基础 CRUD
    List<Role> getAllRoles();
    void add(Role role);
    void update(Role role);
    void delete(Integer id);

    // 💡 核心：分配权限
    void setRoleMenus(Integer roleId, List<Integer> menuIds);

    // 💡 辅助：获取权限（用于前端回显）
    List<Integer> getRoleMenuIds(Integer roleId);
}