package com.weilun.myownstock.user;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    @GetMapping("/me")
    public Long getUserId(@AuthenticationPrincipal Long userId) {
        return userId;
    }
}
