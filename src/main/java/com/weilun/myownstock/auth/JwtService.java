package com.weilun.myownstock.auth;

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
}
