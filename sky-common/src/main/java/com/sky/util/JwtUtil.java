package com.sky.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import java.nio.charset.StandardCharsets;

public class JwtUtil {

    /**
     * 解析token
     *
     * @param secretKey jwt密钥, 此密钥一定要保留好在服务端, 不能暴露出去, 否则签名就可以被伪造, 如果对接多个客户端建议改造成多个
     * @param token     加密后的token
     * @return Claims对象
     */
    public static Claims parse(String secretKey, String token) {
        return Jwts.parser()
                .setSigningKey(secretKey.getBytes(StandardCharsets.UTF_8))
                .parseClaimsJws(token)
                .getBody();
    }
}
