package com.example.demo.service;
import com.example.demo.common.PageResult;
import com.example.demo.pojo.User;
import com.example.demo.common.Result;
import com.example.demo.pojo.query.UserPageQuery;
import java.util.List;

import java.util.Map;

//public interface UserService {
//    Result login(String username, String password);
//    Result findAll();               // 查询所有
//    Result add(User user);          // 新增
//    Result update(User user);       // 更新
//    Result delete(Integer id);      // 删除
//    Result register(User user);
//    Result refreshToken(String refreshToken);
//    PageResult<User> findByPage(UserPageQuery query);
//}

public interface UserService {
    // 💡 登录成功返回包含双 Token 的 Map
//    Result<Map<String, String>> login(String username, String password);
    Result<Map<String, Object>> login(String username, String password);
    // 💡 查询所有返回用户列表
    Result<List<User>> findAll();

    // 💡 增删改注册通常返回 String 提示消息
    Result<String> register(User user);
    Result<String> add(User user);
    Result<String> update(User user);
    Result<String> delete(Integer id);

    // 💡 续期返回新的 AccessToken
    Result<String> refreshToken(String refreshToken);

    PageResult<User> findByPage(UserPageQuery query);

    /**
     * 修改用户角色（职位）
     */
    void updateUserRole(Integer userId, Integer roleId);
}