package com.example.demo.service.impl;

import com.example.demo.exception.ServiceException;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.mapper.RoleMenuMapper;
import com.example.demo.pojo.Role;
import com.example.demo.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private RoleMenuMapper roleMenuMapper;

    @Override
    public List<Role> getAllRoles() {
        return roleMapper.selectAll();
    }

    @Override
    public void add(Role role) {
        // 打印要校验的code值，看是否是前端传的TeamLeader
        System.out.println("准备校验的角色编码：" + role.getCode());

        // 校验唯一编码
        int count = roleMapper.countByCode(role.getCode());
        System.out.println("数据库中该编码的数量：" + count); // 正常应该是0

        if (count > 0) {
            throw new ServiceException("角色编码 " + role.getCode() + " 已存在");
        }

        // 入库
        if (roleMapper.insert(role) <= 0) {
            throw new ServiceException("新增角色失败");
        }
    }

    @Override
    public void update(Role role) {
        if (roleMapper.update(role) <= 0) {
            throw new ServiceException("修改失败，角色可能不存在");
        }
    }

    @Override
    @Transactional // 💡 事务：删除角色 + 删除关联关系，要么都成，要么都败
    public void delete(Integer id) {
        // 1. 先删除中间表（sys_role_menu）里的关联数据
        // 如果不删这个，数据库有外键约束的话会报错；没有外键的话会留垃圾数据
        roleMenuMapper.deleteRoleMenus(id);

        // 2. 再删除角色本身
        if (roleMapper.delete(id) <= 0) {
            throw new ServiceException("删除角色失败");
        }
    }

    /**
     * 核心逻辑：给角色重新分配菜单
     * 比如：把 id=1 的角色权限，重置为 [1, 2, 5]
     */
    @Override
    @Transactional // 💡 必须加事务
    public void setRoleMenus(Integer roleId, List<Integer> menuIds) {
        // 1. 先把这个角色原本拥有的权限全删光！(简单粗暴且有效)
        roleMenuMapper.deleteByRoleId(roleId);

        // 2. 如果前端传了新的菜单ID，就批量加进去
        if (menuIds != null && !menuIds.isEmpty()) {
            int rows = roleMenuMapper.insertBatch(roleId, menuIds);
            if (rows != menuIds.size()) {
                // 这一步通常不会发生，除非数据库炸了，为了严谨可以写
                 throw new ServiceException("权限分配部分失败");
            }
        }
    }

    @Override
    public List<Integer> getRoleMenuIds(Integer roleId) {
        return roleMenuMapper.selectMenuIdsByRoleId(roleId);
    }
}