package com.weilun.myownstock.auth;

import com.weilun.myownstock.auth.dto.RotatedToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;

@Service
public class RefreshTokenService {

    private static final Logger log = LoggerFactory.getLogger(RefreshTokenService.class);

    private final RefreshTokenRepo refreshTokenRepo;

    private final JwtProperties jwtProperties;

    private final SecureRandom secureRandom = new SecureRandom();

    public RefreshTokenService(RefreshTokenRepo refreshTokenRepo, JwtProperties jwtProperties) {
        this.refreshTokenRepo = refreshTokenRepo;
        this.jwtProperties = jwtProperties;
    }

    // 雜湊
    private String hash(String rawToken) {
        String hashToken;
        try {
            // 每次都拿新的，非執行緒安全（有內部狀態）
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            byte[] tokenBytes = instance.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            hashToken = HexFormat.of().formatHex(tokenBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
        return hashToken;
    }

    // 創建隨機字串的 refresh token 字串
    public String issue(Long userId) {
        // 建立長度32的亂數
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        String rawToken = encoder.encodeToString(bytes);
        String hash = hash(rawToken);
        RefreshTokenEntity refreshToken = new RefreshTokenEntity(userId, hash, Instant.now().plus(jwtProperties.refreshTokenTtl()));
        refreshTokenRepo.save(refreshToken);
        return rawToken;
    }

    /**
     * 驗證並換新 refresh token
     *
     * @param rawToken
     * @return
     */
    @Transactional(noRollbackFor = RefreshTokenReuseException.class)
    public RotatedToken rotate(String rawToken) {
        Instant now = Instant.now();
        String hash = hash(rawToken);
        RefreshTokenEntity refreshToken = refreshTokenRepo.findByTokenHash(hash).orElseThrow(InvalidRefreshTokenException::new);
        // 已撤銷的情況，撤銷此使用者所有token ，丟重複使用例外
        Long userId = refreshToken.getUserId();
        if (refreshToken.getRevokedAt() != null) {
            refreshTokenRepo.revokeAllActiveByUserId(now, userId);
            log.warn("此 token 已被撤銷，撤銷當前使用者：{} 的所有 refresh token。", userId);
            throw new RefreshTokenReuseException();
        }
        // 已過期，丟例外
        if (!refreshToken.getExpiresAt().isAfter(now)) {
            throw new InvalidRefreshTokenException();
        }
        // 不用呼叫save，交易提交時會自動更新
        refreshToken.setRevokedAt(now);
        return new RotatedToken(userId, issue(userId));
    }

    /**
     * 登出時，將當前 refresh token 設定撤銷
     */
    @Transactional
    public void revoke(String rawToken) {
        refreshTokenRepo.findByTokenHash(hash(rawToken)).filter(token -> token.getRevokedAt() == null)
                .ifPresent(token -> token.setRevokedAt(Instant.now()));
    }
}
