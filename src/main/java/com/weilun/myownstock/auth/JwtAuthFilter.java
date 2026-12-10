package com.weilun.myownstock.auth;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer ")) {
            String token = authorization.substring("Bearer ".length());
            if (!token.isBlank()) {
                try {
                    Long  userId = jwtService.parseUserId(token);
                    // 驗證通過，放身份
                    UsernamePasswordAuthenticationToken authenticated =
                            UsernamePasswordAuthenticationToken.authenticated(userId, null, List.of());
                    // 建一個新的 context 避免去修改現有的
                    SecurityContext context = SecurityContextHolder.createEmptyContext();
                    context.setAuthentication(authenticated);
                    SecurityContextHolder.setContext(context);
                } catch (ExpiredJwtException e) {
                    // 過期，不擋只記原因，要擋在AuthorizationFilter處理
                    request.setAttribute("auth_error", "token_expired");
                } catch (JwtException | IllegalArgumentException e) {
                    // 簽章錯誤等
                }
            }

        }
        filterChain.doFilter(request, response);
    }
}
