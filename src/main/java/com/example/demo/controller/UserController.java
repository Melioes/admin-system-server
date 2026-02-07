package com.example.demo.controller;

import com.example.demo.common.PageResult;
import com.example.demo.exception.ServiceException;
import com.example.demo.pojo.User;
import com.example.demo.pojo.query.UserPageQuery;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.common.Result;

import javax.validation.Valid;
import java.util.List;

// 放在这里！这个注解的作用是允许来自其他端口（比如 Vue 的 5173）的访问
@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    // 💡 返回的是用户列表 List<User>
    public Result<List<User>> list() {
        return userService.findAll();
    }

    @PostMapping("/add")
    public Result<String> add(@Valid @RequestBody User user) {
        return userService.add(user);
    }

    @PutMapping("/update")
    public Result<String> update(@RequestBody User user) {
        return userService.update(user);
    }

    @DeleteMapping("/delete")
    public Result<String> delete(@RequestParam Integer id) {
        return userService.delete(id);
    }

    @GetMapping("/test/error")
    // 💡 即使抛异常，声明返回值类型也是个好习惯
    public Result<Object> testError() {
        throw new ServiceException("这是一次完美的异常捕获测试！");
    }

    @GetMapping("/page")

    public Result<PageResult<User>> page(UserPageQuery query) {
        return Result.success(userService.findByPage(query));
    }

    /**
     * 修改用户职位（角色）
     * 请求路径示例：POST /api/user/role/2
     * 请求体示例：5
     */
    @PostMapping("/role/{userId}")
    public Result<Void> updateUserRole(@PathVariable Integer userId, @RequestBody Integer roleId) {
        // 核心逻辑：更新关联表 sys_user_role
        userService.updateUserRole(userId, roleId);
        return Result.success("职位调整成功");
    }
}