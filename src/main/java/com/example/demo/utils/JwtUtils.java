package com.example.demo.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.Map;

public class JwtUtils {
    private static final String SECRET_STRING = "itheima_itheima_itheima_itheima_itheima_itheima";
    private static final Key signKey = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    // 💡 设置两个不同的有效期
//    private static final Long ACCESS_EXPIRE = 3600000L;          // AccessToken: 1小时 (短命)
    private static final Long ACCESS_EXPIRE = 60000L;
    private static final Long REFRESH_EXPIRE = 1296000000L;      // RefreshToken: 15天 (长命)
    //测试验证使用
    // AccessToken：1分钟 (60 * 1000)
//    private static final Long ACCESS_EXPIRE = 60000L;
//
//    // RefreshToken：2分钟 (120 * 1000)
//    private static final Long REFRESH_EXPIRE = 120000L;

    /**
     * 生成 AccessToken (用于业务请求)
     */
    public static String createAccessToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .signWith(signKey, SignatureAlgorithm.HS256)
                .setExpiration(new Date(System.currentTimeMillis() + ACCESS_EXPIRE))
                .compact();
    }

    /**
     * 生成 RefreshToken (用于刷新票据)
     */
    public static String createRefreshToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .signWith(signKey, SignatureAlgorithm.HS256)
                .setExpiration(new Date(System.currentTimeMillis() + REFRESH_EXPIRE))
                .compact();
    }

    /**
     * 解析 Token (两者通用，因为签名算法一致)
     */
    public static Map<String, Object> parseToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(signKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims;
    }
}