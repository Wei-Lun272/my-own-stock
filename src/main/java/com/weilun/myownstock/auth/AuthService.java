package com.weilun.myownstock.auth;

import com.weilun.myownstock.auth.dto.*;
import com.weilun.myownstock.user.AppUserEntity;
import com.weilun.myownstock.user.AppUserRepo;
import org.jspecify.annotations.NonNull;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final JwtService jwtService;

    private final RefreshTokenService refreshTokenService;

    private final AppUserRepo appUserRepo;

    private final PasswordEncoder passwordEncoder;

    public AuthService(JwtService jwtService, RefreshTokenService refreshTokenService, AppUserRepo appUserRepo, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.appUserRepo = appUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // 註冊
    @Transactional
    public RegisterRes register(RegisterReq req) {
        if (appUserRepo.existsByUsername(req.username())) throw new UsernameAlreadyExistsException();
        String passwordHash = passwordEncoder.encode(req.password());
        AppUserEntity appUser = new AppUserEntity(req.username(), passwordHash);
        try {
            appUser = appUserRepo.save(appUser);
        } catch (DataIntegrityViolationException e) {
            throw new UsernameAlreadyExistsException(e);
        }
        return new RegisterRes(appUser.getId(), appUser.getUsername());
    }

    // 登入
    public LoginRes login(LoginReq req) {
        // 帳號不存在
        AppUserEntity appUser = appUserRepo.findByUsername(req.username()).orElseThrow(InvalidCredentialsException::new);

        // 密碼不符
        if (!passwordEncoder.matches(req.password(), appUser.getPasswordHash()))
            throw new InvalidCredentialsException();

        return getLoginRes(appUser.getId(), refreshTokenService.issue(appUser.getId()));
    }

    /** 更新 ＪＷＴ
     * 不加 @Transactional：外層有交易時，rotate 會加入外層交易。
     * RefreshTokenReuseException 傳到外層時，外層沒有設定 noRollbackFor，會整個回滾，「撤銷全部」也會被回滾。
     * @param refreshToken
     * @return
     */
    public LoginRes refresh(String refreshToken) {
        RotatedToken rotate = refreshTokenService.rotate(refreshToken);
        return getLoginRes(rotate.userId(), rotate.refreshToken());
    }

    public void logout(String refreshToken) {
        refreshTokenService.revoke(refreshToken);
    }

    private @NonNull LoginRes getLoginRes(Long userId, String refreshToken) {
        String accessToken = jwtService.generateAccessToken(userId);
        long accessTokenTtlSeconds = jwtService.getAccessTokenTtlSeconds();
        return new LoginRes(accessToken, "Bearer", accessTokenTtlSeconds, refreshToken);
    }
}
