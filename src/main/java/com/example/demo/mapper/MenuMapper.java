package com.example.demo.mapper;

import com.example.demo.pojo.Menu;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface MenuMapper {
    // 💡 只保留方法定义，删除 @Select 注解
    List<Menu> selectAll();

    // 💡 只保留方法定义，删除 @Insert 注解
    int insertMenu(Menu menu);

    // 💡 顺便把修改和删除也定义了，反正 XML 里也要写
    int updateMenu(Menu menu);

    int deleteMenu(Integer id);
    // 💡 检查是否有子菜单
    int countChildren(Integer id);

    // 💡 检查是否有关联角色（假设关联表叫 sys_role_menu）
    int countRoleUsage(Integer id);
    List<Menu> selectMenusByRoleId(Integer roleId);
}