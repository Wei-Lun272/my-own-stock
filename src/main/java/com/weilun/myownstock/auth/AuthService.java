package com.weilun.myownstock.auth;

import com.weilun.myownstock.auth.dto.LoginReq;
import com.weilun.myownstock.auth.dto.LoginRes;
import com.weilun.myownstock.auth.dto.RegisterReq;
import com.weilun.myownstock.auth.dto.RegisterRes;
import com.weilun.myownstock.user.AppUserEntity;
import com.weilun.myownstock.user.AppUserRepo;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final JwtService jwtService;

    private final AppUserRepo appUserRepo;

    private final PasswordEncoder passwordEncoder;

    public AuthService(JwtService jwtService, AppUserRepo appUserRepo, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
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

        String accessToken = jwtService.generateAccessToken(appUser.getId());
        long accessTokenTtlSeconds = jwtService.getAccessTokenTtlSeconds();
        return new LoginRes(accessToken, "Bearer", accessTokenTtlSeconds);
    }
}
