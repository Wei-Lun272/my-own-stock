package com.weilun.myownstock.auth;


import com.weilun.myownstock.auth.dto.LoginReq;
import com.weilun.myownstock.auth.dto.LoginRes;
import com.weilun.myownstock.auth.dto.RegisterReq;
import com.weilun.myownstock.auth.dto.RegisterRes;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
