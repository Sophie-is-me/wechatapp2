package com.ansidale.utils.loginconfig;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            @NotNull HttpServletResponse response,
            @NotNull Object handler) throws Exception {
        // 1. 从请求头获取 token
        String token = request.getHeader("access-token");
        if (token == null || token.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        try {
            // 2. 解析 token
            Claims claims = JwtUtils.parseToken(token);
            Long userId = claims.get("userId", Long.class);
            String phone = claims.get("phone", String.class);
            // 3. 保存到 ThreadLocal，方便后续业务取用
            LoginUserHolder.setLoginUser(new LoginUser(userId, phone));
            return true;

        } catch (Exception e) {
            // 4. token 无效
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
    }

    @Override
    public void afterCompletion(@NotNull HttpServletRequest request,
                                @NotNull HttpServletResponse response,
                                @NotNull Object handler,
                                Exception ex) throws Exception {
        // 5. 请求结束后清理 ThreadLocal，防止内存泄漏
        LoginUserHolder.clear();
    }
}


