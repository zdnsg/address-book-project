package com.example.addressbook.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class TokenService {

    // 1. 创建一个安全的密钥 (Key)
    // HMAC-SHA 算法要求的最小密钥长度是 256 位 (32 字节)
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 2. Token 有效期 (这里设置为 1 天)
    private static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000; // 1 day in milliseconds

    /**
     * 生成 Token
     * @param userId 用户ID
     * @return JWT Token 字符串
     */
    public String generateToken(Long userId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                // "sub" (Subject) 字段，我们用它来存放 userId
                .setSubject(Long.toString(userId))
                // 签发时间
                .setIssuedAt(now)
                // 过期时间
                .setExpiration(expiryDate)
                // 使用 HS256 算法和我们的密钥进行签名
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 验证 Token，并从中解析出 userId
     * @param token JWT Token 字符串
     * @return 用户ID (如果 Token 有效) / null (如果 Token 无效或过期)
     */
    public Long validateToken(String token) {
        try {
            // 使用同一个密钥来解析 Token
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            // 从 "sub" 字段中获取 userId
            String userIdStr = claims.getSubject();
            return Long.parseLong(userIdStr);

        } catch (Exception e) {
            // 如果解析失败 (Token 过期、签名不匹配等)，则 Token 无效
            // e.g., ExpiredJwtException, SignatureException, MalformedJwtException
            return null;
        }
    }
}