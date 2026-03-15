package com.skytakeout.utils;

import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT工具类：生成登录令牌（token），核心作用是根据员工ID生成加密的身份凭证
 */
public class JwtUtil {
    // 1. 加密密钥（自定义，越复杂越好，企业开发中建议放在配置文件）
    private static final String SECRET_KEY = "sky_take_out_2026@#$%^&*";
    // 2. 令牌过期时间：2小时（单位：毫秒）
    private static final long EXPIRE_TIME = 7200000L;

    /**
     * 生成JWT令牌
     * @param userId 要存储在令牌中的核心数据（员工ID）
     * @return 加密后的JWT令牌字符串
     */
    public static String generateToken(Long userId) {
        // ① 构建JWT对象
        JwtBuilder jwtBuilder = Jwts.builder()
                // ② 存储核心数据：员工ID（subject是JWT标准字段，用于存放唯一标识）
                .setSubject(userId.toString())
                // ③ 设置令牌过期时间：当前时间 + 2小时
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                // ④ 加密算法+密钥：HS256是常用对称加密算法，密钥需保密
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes(StandardCharsets.UTF_8));

        // ⑤ 生成最终的令牌字符串并返回
        return jwtBuilder.compact();
    }
}