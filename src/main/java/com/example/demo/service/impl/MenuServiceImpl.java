package com.example.demo.service.impl;

import com.example.demo.exception.ServiceException;
import com.example.demo.mapper.MenuMapper;
import com.example.demo.pojo.Menu;
import com.example.demo.pojo.vo.MenuVO;
import com.example.demo.service.MenuService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {
    @Autowired
    private MenuMapper menuMapper;

    @Override
    public List<MenuVO> getMenuTree() {
        List<Menu> allMenus = menuMapper.selectAll();
        System.out.println("从数据库查到的原始数据：" + allMenus);
        List<MenuVO> allVOs = allMenus.stream().map(m -> {
            MenuVO vo = new MenuVO();
            BeanUtils.copyProperties(m, vo);
            // 💡 关键：手动补齐 BeanUtils 没能自动拷贝的 parentId
            vo.setParentId(m.getParentId());
            return vo;
        }).collect(Collectors.toList());

        return allVOs.stream()
                // 💡 使用 Objects.equals(a, b) 代替 a == b，安全防止空指针
                .filter(m -> Objects.equals(m.getParentId(), 0L))
                .peek(m -> m.setChildren(getChildren(m, allVOs)))
                .sorted(Comparator.comparing(MenuVO::getSortNum))
                .collect(Collectors.toList());
    }

    private List<MenuVO> getChildren(MenuVO root, List<MenuVO> all) {
        return all.stream()
                .filter(m -> m.getParentId().equals(root.getId())) // 💡 这里建议换成 Objects.equals
                .peek(m -> m.setChildren(getChildren(m, all)))
                .sorted(Comparator.comparing(MenuVO::getSortNum)) // 💡 子菜单最好也排个序
                .collect(Collectors.toList());
    }

    @Override
    public List<MenuVO> getTreeByRoleId(Integer roleId) {
        // 1. 调用 Mapper 查出该角色拥有的“扁平”菜单列表
        // 💡 对应你 XML 里的 selectMenusByRoleId
        List<Menu> roleMenus = menuMapper.selectMenusByRoleId(roleId);

        // 2. 将 Menu 转换为 MenuVO (复用你现有的转换逻辑)
        List<MenuVO> allVOs = roleMenus.stream().map(m -> {
            MenuVO vo = new MenuVO();
            BeanUtils.copyProperties(m, vo);
            vo.setParentId(m.getParentId());
            return vo;
        }).collect(Collectors.toList());

        // 3. 构建树形结构 (复用你现有的 filter 和 getChildren 逻辑)
        return allVOs.stream()
                .filter(m -> Objects.equals(m.getParentId(), 0L)) // 找一级菜单
                .peek(m -> m.setChildren(getChildren(m, allVOs))) // 递归找子菜单
                .sorted(Comparator.comparing(MenuVO::getSortNum)) // 排序
                .collect(Collectors.toList());
    }

    @Override
    public boolean add(Menu menu) {
        // 调用 Mapper 的 insertMenu 方法
        return menuMapper.insertMenu(menu) > 0;
    }

    @Override
    public boolean update(Menu menu) {
        // 1. 防止逻辑死循环
        if (menu.getId() != null && menu.getId().equals(menu.getParentId())) {
            throw new ServiceException("修改失败：上级菜单不能选择自己");
        }

        // 2. 这里可以进一步检查：parentId 对应的菜单是否真实存在（可选）

        return menuMapper.updateMenu(menu) > 0;
    }
    @Override
    public boolean delete(Integer id) {
        // 1. 检查是否有子菜单
        if (menuMapper.countChildren(id) > 0) {
            // 这里抛出异常，前端会收到错误信息
            throw new ServiceException("该菜单下还有子菜单，无法直接删除！");
        }

        // 2. 检查是否有角色关联
        // 注意：如果你的数据库里还没建 sys_role_menu 这张表，这一行会报错。
        // 如果还没建表，可以先注释掉下面这几行。

// 2. 💡 解开注释：检查角色关联
        // 如果这个菜单已经被分配给了某些角色，必须先去把权限解除才能删菜单
        if (menuMapper.countRoleUsage(id) > 0) {
            throw new ServiceException("该菜单已分配给角色，请先在角色管理中解除关联！");
        }


        // 3. 只有通过了检查，才执行真正的删除动作
        return menuMapper.deleteMenu(id) > 0;
    }
}