package com.ansidale.utils.loginconfig;

import com.ansidale.utils.util.AssertUtil;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtils {
    private static final SecretKey secretKey = Keys.hmacShaKeyFor("MGRy8GUfKmub2aVHWA7HS6NQuWCNmDZX".getBytes());//生成对称密钥
    //生成jwt
    public static String createToken(Long userid, String openid) {
        //完成jwt的生成
        return Jwts.builder().
                setExpiration(new Date(System.currentTimeMillis() + 3600000 * 24*356)).
                setSubject("LOGIN USER").//描述标识
                claim("userId", userid).//添加userid字段
                claim("openid", openid).//添加phone字段
                signWith(secretKey, SignatureAlgorithm.HS256).//签名，使用密钥
                compact();
    }
    //解析jwt
    public static Claims parseToken(String token) {
        AssertUtil.notNull(token, 10001, "未登录");
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey) // 保证和 createToken 用的是同一个 key
                    .build()
                    .parseClaimsJws(token)
                    .getBody(); // 拿到 payload 部分
        } catch (JwtException e) {
            throw new RuntimeException("token非法");
        }
    }
    //测试生成token
    public static void main(String[] args) {
        System.out.println(createToken(1L, "15237357427"));
        System.out.println(0.58 * 100);
    }

}
