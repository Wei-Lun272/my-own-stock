package com.weilun.myownstock.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;

    private final Duration accessTokenTtl;

    public JwtService(JwtProperties jwtProperties) {
        byte[] decode = Decoders.BASE64.decode(jwtProperties.secret());
        this.key = Keys.hmacShaKeyFor(decode);
        this.accessTokenTtl = jwtProperties.accessTokenTtl();
    }

    public String generateAccessToken(Long userId) {
        Instant now = Instant.now();
        Instant expiry = now.plus(accessTokenTtl);
        return Jwts.builder()
                .subject(userId.toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(key)
                .compact();
    }

    // 回傳持續時間（幾秒後過期）
    public long getAccessTokenTtlSeconds(){
        return accessTokenTtl.toSeconds();
    }

    /**
     * 驗證簽章和過期時間，成功就回傳使用者 id
     * @param token Jwt access token
     * @return 使用者Id
     */
    public Long parseUserId(String token) {
        Claims payload = Jwts.parser().verifyWith(key)
                .build()
                // 驗證簽章、檢查過期時間，任一項失敗就噴錯
                .parseSignedClaims(token)
                .getPayload();
        String subject = payload.getSubject();

        return Long.parseLong(subject);
    }
}
