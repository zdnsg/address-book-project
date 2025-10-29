package com.example.addressbook.config;

import com.example.addressbook.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private TokenService tokenService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // 1. 我们需要先配置 CORS，这对于让 Spring Security 允许 OPTIONS 请求至关重要
        http.cors() // 激活 Spring 自动配置的 CORS（它会去找 WebConfig 里的设置）
                .and()
                // 2. 禁用 CSRF
                .csrf().disable()

                // 3. 设置 Session 管理策略为 STATELESS（无状态）
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)

                .and()

                // 4. 配置请求授权规则
                .authorizeRequests(authorize -> authorize
                        // 5. 【【【最终修复】】】
                        // 允许所有浏览器的 "探路" (OPTIONS) 请求
                        .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 6. 允许对 /register 和 /login 接口的 POST 请求
                        .antMatchers(HttpMethod.POST, "/api/users/register", "/api/users/login").permitAll()

                        // 7. 其他所有请求 (anyRequest) 都必须经过认证 (authenticated)
                        .anyRequest().authenticated()
                )

                // 8. 添加我们自定义的 Token 过滤器
                .addFilterBefore(new JwtAuthenticationFilter(tokenService), UsernamePasswordAuthenticationFilter.class);
    }
}