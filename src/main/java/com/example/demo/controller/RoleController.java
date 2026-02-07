package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.pojo.Role;
import com.example.demo.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // --- 基础 CRUD ---

    @GetMapping("/list")
    public Result<List<Role>> list() {
        return Result.success(roleService.getAllRoles());
    }

    @PostMapping("/add")
    public Result<Role> add(@Validated @RequestBody Role role) {
        System.out.println("接收到的角色参数：" + role);
        roleService.add(role);
        return Result.success("新增成功", role);
    }

    @PutMapping("/update")
    public Result<Void> update(@Validated @RequestBody Role role) {
        roleService.update(role);
        return Result.success("修改成功");
    }

    @DeleteMapping("/delete/{id}") // 💡 在路径里明确加上 delete
    public Result<Void> delete(@PathVariable Integer id) {
        roleService.delete(id);
        return Result.success("删除成功");
    }

    // --- 权限分配核心接口 ---

    // 1. 获取当前角色的菜单权限（用于前端树形勾选框的回显）
    @GetMapping("/perm/{roleId}")
    public Result<List<Integer>> getRoleMenus(@PathVariable Integer roleId) {
        return Result.success(roleService.getRoleMenuIds(roleId));
    }

    // 2. 保存分配好的权限
    // 前端传参示例：[1, 2, 5, 8]
    @PostMapping("/perm/{roleId}")
    public Result<Void> saveRoleMenus(@PathVariable Integer roleId, @RequestBody List<Integer> menuIds) {
        roleService.setRoleMenus(roleId, menuIds);
        return Result.success("权限分配成功");
    }
}