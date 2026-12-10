package com.weilun.myownstock.auth;

import com.weilun.myownstock.common.dto.ErrorRes;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;

/**
 * 實作 AuthenticationEntryPoint
 * 負責在 ExceptionTranslationFilter（決定401/403） 接住 AuthorizationFilter 拋出 『權限不足（沒登入/權限不夠）』例外時處理，會呼叫 AuthenticationEntryPoint 進行回應
 */
@Component
public class JsonAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final JsonMapper mapper;

    public JsonAuthenticationEntryPoint(JsonMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        // UTF-8 避免中文亂碼
        response.setContentType("application/json;charset=UTF-8");
        // 讀取 auth_error 屬性，判斷是不是超時，不是則都回傳 "unauthorized"
        Object authError = request.getAttribute("auth_error");
        ErrorRes errorRes;
        if ("token_expired".equals(authError)){
            errorRes = new ErrorRes("token_expired", "登入已過期，請重新取得 Token");
        } else {
            errorRes = new ErrorRes("unauthorized", "未登入或 Token 無效");
        }
        mapper.writeValue(response.getWriter(), errorRes);
    }
}
