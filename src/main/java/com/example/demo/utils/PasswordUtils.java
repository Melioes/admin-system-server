package com.example.demo.utils;

import com.example.demo.common.Constants;
import org.springframework.util.DigestUtils;

public class PasswordUtils {

    /**
     * 统一加盐加密方法
     * @param password 原始密码（或前端预处理后的MD5）
     * @return 存储到数据库的最终哈希值
     */
    public static String encrypt(String password) {
        if (password == null) return null;
        // 统一加密公式：MD5(密码 + 盐)
        return DigestUtils.md5DigestAsHex((password + Constants.PASSWORD_SALT).getBytes());
    }

    /**
     * 密码比对方法（可选，增加可读性）
     * @param inputPassword 输入的密码
     * @param dbPassword 数据库存的密码
     * @return 是否匹配
     */
    public static boolean matches(String inputPassword, String dbPassword) {
        return encrypt(inputPassword).equals(dbPassword);
    }
}