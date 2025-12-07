package com.example.portfolio2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // 🚨🚨🚨 /about 경로를 permitAll() 대상에 추가합니다. 🚨🚨🚨
                        // ✅ 인증 없이 접근 허용되는 경로 목록
                        .requestMatchers(
                                "/", "/register", "/signup", "/login",
                                "/about", // 새로 추가된 About Me 페이지
                                "/guestbook", "/guestbook/**",
                                "/css/**", "/js/**", "/images/**", // 정적 리소스
                                "/h2-console/**", // H2 콘솔
                                "/detail/**" // 기타 상세 페이지
                        ).permitAll()

                        // 나머지 모든 요청은 인증을 요구합니다.
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/") // 로그아웃 성공 시 홈으로 리디렉션하도록 수정
                        .permitAll()
                )
                // H2 콘솔 사용을 위해 frameOptions를 비활성화합니다.
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}