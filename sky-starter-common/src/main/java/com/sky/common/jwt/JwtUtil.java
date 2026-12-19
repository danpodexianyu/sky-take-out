package com.sky.common.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.lang.Assert;
import org.apache.commons.lang3.Validate;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

/**
 * JSON web token (JWT)工具类
 * <p>
 * secretKey生成命令: openssl rand -base64 32
 *
 * @author ryan fawcett
 * @since 0.0.1
 */
public final class JwtUtil {

    private JwtUtil() {
    }

    /**
     * 创建JWT token
     *
     * @param secretKey secret密钥 (至少256bit)
     * @param ttlMillis 有效期, 毫秒
     * @param claims    载荷信息
     * @return JWT token
     */
    public static String createToken(SecretKey secretKey, long ttlMillis, Map<String, Object> claims) {
        Validate.validState(ttlMillis > 0, "ttlMillis must be greater than 0");

        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + ttlMillis))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    /**
     * 解析token, 获取载荷新信息
     *
     * @param secretKey 密钥
     * @param token     token
     * @return 载荷信息
     */
    public static Claims parseToken(SecretKey secretKey, String token) {
        Validate.notBlank(token, "token must be not blank");

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
