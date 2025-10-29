package com.example.addressbook.config;

import com.example.addressbook.service.TokenService;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;

/**
 * 这是一个 JWT 令牌认证过滤器。
 * 它会拦截所有（除了登录注册外）的请求，检查 Header 中是否有有效的 Token。
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;

    public JwtAuthenticationFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. 从请求头中获取 Authorization 字段
        final String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header == null || !header.startsWith("Bearer ")) {
            // 如果没有 Token，直接放行（后续的 Spring Security 会拦截）
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 截取 Token（"Bearer " 后面那部分）
        final String token = header.substring(7);

        Long userId = tokenService.validateToken(token);
        if (userId == null) {
            // Token 无效或已过期
            filterChain.doFilter(request, response);
            return;
        }

        // 3. Token 有效，为这个请求创建一个“认证凭证”
        // 我们这里简化了，没有去数据库查用户，而是直接信任 Token 里的 userId
        // Spring Security 需要一个 UserDetails 对象
        UserDetails userDetails = User.builder()
                .username(userId.toString()) // 用户名我们就用 userId 的字符串
                .password("") // 密码不重要
                .authorities(Collections.emptyList()) // 权限列表为空
                .build();

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );

        // 4. 将“认证凭证”放入 Spring Security 的上下文中
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 5. 放行请求
        filterChain.doFilter(request, response);
    }
}