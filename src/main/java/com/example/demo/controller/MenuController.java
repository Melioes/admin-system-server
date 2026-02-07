package com.example.demo.controller;

import com.example.demo.common.Result;

import com.example.demo.pojo.Menu;
import com.example.demo.pojo.vo.MenuVO;
import com.example.demo.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {
    @Autowired
    private MenuService menuService;

    @GetMapping("/tree")
    public Result<List<MenuVO>> getMenuTree() { // 💡 指定泛型
        return Result.success(menuService.getMenuTree());
    }

    // 1. 新增菜单
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Menu menu) {
        menuService.add(menu); // 如果失败（如数据库异常），会自动进入 ExceptionHandler
        return Result.success("新增成功"); // 如果能走到这一行，必然是成功了
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Menu menu) {
        menuService.update(menu);
        return Result.success("修改成功");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        menuService.delete(id);
        return Result.success("删除成功");
    }
}