package com.example.demo.service.impl;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.mapper.UserMapper;
import com.example.demo.mapper.UserRoleMapper;
import com.example.demo.pojo.User;
import com.example.demo.pojo.query.UserPageQuery;
import com.example.demo.pojo.vo.MenuVO;
import com.example.demo.service.MenuService;
import com.example.demo.service.UserService;
import com.example.demo.utils.JwtUtils;
import com.example.demo.utils.PasswordUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRoleMapper userRoleMapper; // 注入
    @Autowired
    private MenuService menuService;       // 注入
    @Override
    public Result<String> register(User user) {
        User dbUser = userMapper.getByUsername(user.getUsername());
        if (dbUser != null) {
            return Result.error("该用户名已被占用");
        }
        if (user.getGender() == null) user.setGender("男");
        if (user.getAge() == null) user.setAge(18);

        user.setPassword(PasswordUtils.encrypt(user.getPassword()));
        userMapper.insert(user);
        // 💡 这里的 Result 会自动推导为 Result<String>
        return Result.success("注册成功，快去登录吧！");
    }

    @Override
// 💡 注意：返回值泛型改为 Map<String, Object>，因为包含了 String 和 List
    public Result<Map<String, Object>> login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return Result.error("用户名和密码不能为空");
        }

        String finalHash = PasswordUtils.encrypt(password);
        System.out.println("生成的哈希值是：" + finalHash);
        User dbUser = userMapper.getByUsernameAndPassword(username, finalHash);

        if (dbUser != null) {
            // 1. 生成 Token (保留你原有的逻辑)
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", dbUser.getId());
            claims.put("username", dbUser.getUsername());

            String accessToken = JwtUtils.createAccessToken(claims);
            String refreshToken = JwtUtils.createRefreshToken(claims);

            // 2. 💡 动态权限核心：获取该用户的角色并查询菜单树
            List<Integer> roleIds = userRoleMapper.getRoleIdsByUserId(dbUser.getId());
            List<MenuVO> menuTree = new ArrayList<>();

            if (roleIds != null && !roleIds.isEmpty()) {
                // 拿到第一个角色关联的权限菜单树
                menuTree = menuService.getTreeByRoleId(roleIds.get(0));
            }

            // 3. 💡 组装返回结果：改为 Map<String, Object>
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("accessToken", accessToken);
            resultMap.put("refreshToken", refreshToken);
            resultMap.put("menuList", menuTree); // 菜单树加入返回结果
            resultMap.put("username", dbUser.getUsername());

            return Result.success("登录成功", resultMap);
        }

        return Result.error("用户名或密码错误");
    }

    @Override
    public Result<String> refreshToken(String refreshToken) {
        try {
            Map<String, Object> claims = JwtUtils.parseToken(refreshToken);
            claims.remove("exp");
            claims.remove("iat");

            String newAccessToken = JwtUtils.createAccessToken(claims);
            return Result.success("续期成功", newAccessToken);
        } catch (Exception e) {
            return Result.error(401, "身份已过期，请重新登录");
        }
    }

    @Override
    public PageResult<User> findByPage(UserPageQuery query) {

        if (query.getPageNum() == null || query.getPageNum() < 1) query.setPageNum(1);
        if (query.getPageSize() == null || query.getPageSize() < 1) query.setPageSize(10);
        else if (query.getPageSize() > 100) query.setPageSize(100);

        // 2. 开启分页
        PageHelper.startPage(query.getPageNum(), query.getPageSize());

        // 3. 查询
        List<User> userList = userMapper.selectByPage(query);

        // 4. 强转为 Page 对象以获取元数据
        Page<User> page = (Page<User>) userList;

        // 5. 构造完整的 PageResult
        return new PageResult<>(
                page.getTotal(),      // 总条数
                page.getResult(),    // 数据列表
                page.getPageNum(),    // 当前页
                page.getPageSize()    // 每页大小
        );
    }

    @Override
    public Result<List<User>> findAll() {
        List<User> list = userMapper.findAll();
        // 💡 明确返回 Result<List<User>>
        return Result.success(list);
    }

    @Override
    public Result<String> add(User user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getAge() == null || user.getAge() <= 0) {
            return Result.error("年龄必须大于0");
        }
        User dbUser = userMapper.getByUsername(user.getUsername());
        if (dbUser != null) {
            return Result.error("该用户名已被占用");
        }
        String rawPass = (user.getPassword() == null || user.getPassword().isEmpty()) ? "123456" : user.getPassword();
        user.setPassword(PasswordUtils.encrypt(rawPass));

        userMapper.insert(user);
        return Result.success("新增成功");
    }

    @Override
    public Result<String> update(User user) {
        userMapper.update(user);
        return Result.success("修改成功");
    }

    @Override
    public Result<String> delete(Integer id) {
        userMapper.delete(id);
        return Result.success("删除成功");
    }


    @Override
    @Transactional // 建议加上事务，保证删除和插入同时成功或失败
    public void updateUserRole(Integer userId, Integer roleId) {
        // 1. 先根据 userId 删除 sys_user_role 表中的旧职位关联
        userRoleMapper.deleteByUserId(userId);

        // 2. 插入新的关联关系
        userRoleMapper.insertUserRole(userId, roleId);
    }
}