package com.example.demo.service;

import com.example.demo.pojo.Menu;
import com.example.demo.pojo.vo.MenuVO;

import java.util.List;

public interface MenuService {
    List<MenuVO> getMenuTree();
    // 💡 新增：根据角色ID获取过滤后的菜单树
    List<MenuVO> getTreeByRoleId(Integer roleId);
    // 2. 💡 新增：声明 add 方法
    boolean add(Menu menu);

    // 3. 💡 新增：声明 update 方法
    boolean update(Menu menu);

    // 4. 💡 新增：声明 delete 方法
    boolean delete(Integer id);
}