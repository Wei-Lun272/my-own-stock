package com.weilun.myownstock.auth;


import com.weilun.myownstock.auth.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterRes register(@Valid @RequestBody RegisterReq req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public LoginRes login(@Valid @RequestBody LoginReq req) {
        return authService.login(req);
    }

    @PostMapping("/refresh")
    public LoginRes refresh(@Valid @RequestBody RefreshReq req) {
        return authService.refresh(req.refreshToken());
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/logout")
    public void logout(@Valid @RequestBody RefreshReq req) {
        authService.logout(req.refreshToken());
    }
}
