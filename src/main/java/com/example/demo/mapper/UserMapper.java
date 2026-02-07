package com.example.demo.mapper;

import com.example.demo.pojo.User;
import com.example.demo.pojo.query.UserPageQuery;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user")
    List<User> findAll();

    // 1. 修改新增接口：加入 password 字段
    // 当你调用这个方法传一个 User 对象时，MyBatis 会自动去找 user.getPassword()
    @Insert("INSERT INTO user(username, gender, age, password) " +
            "VALUES(#{username}, #{gender}, #{age}, #{password})")
    int insert(User user);

    @Delete("DELETE FROM user WHERE id = #{id}")
    int delete(Integer id);

    // 2. 修改更新接口：通常修改资料时，我们可能也会允许修改密码
    @Update("UPDATE user SET username = #{username}, gender = #{gender}, " +
            "age = #{age}, password = #{password} WHERE id = #{id}")
    int update(User user);

    // 3. 新增：专门用于登录的方法
    // 逻辑：根据前端传来的用户名和加密后的密码，去数据库匹配
    @Select("SELECT * FROM user WHERE username = #{username} AND password = #{password}")
    User getByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
    @Select("select * from user where username = #{username}")
    User getByUsername(String username);

    List<User> selectByPage(UserPageQuery query);
}