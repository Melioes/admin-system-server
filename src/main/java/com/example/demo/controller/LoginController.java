package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LoginController {

    @Autowired
    private UserService userService;


    @PostMapping("/login")
    // 💡 登录成功返回的是包含两个 Token 的 Map
    public Result<Map<String, Object>> login(@RequestBody User user) {
        return userService.login(user.getUsername(), user.getPassword());
    }

    @PostMapping("/register")
    // 💡 注册返回的是成功或失败的 String 消息
    public Result<String> register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/refresh")
    // 💡 刷新 Token 返回的是新的 AccessToken 字符串
    public Result<String> refresh(@RequestBody Map<String, String> params) {
        String refreshToken = params.get("refreshToken");
        return userService.refreshToken(refreshToken);
    }
}