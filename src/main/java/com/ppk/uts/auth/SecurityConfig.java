package com.ppk.uts.auth;

import com.ppk.uts.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtTokenFilter;
    private final CustomUserDetailsService userDetailsService;

    // Menggunakan Constructor Injection untuk semua dependency
    @Autowired
    public SecurityConfig(CustomUserDetailsService userDetailsService, JwtFilter jwtTokenFilter) {
        this.userDetailsService = userDetailsService;
        this.jwtTokenFilter = jwtTokenFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http, PasswordEncoder passwordEncoder) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
        return authenticationManagerBuilder.build();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Menonaktifkan CSRF
         http.csrf().disable();

        // Mengatur session management menjadi STATELESS karena menggunakan JWT
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);

        // Mengatur otorisasi request
        http.authorizeRequests()
                .requestMatchers("/register", "/login","/docs/**").permitAll() // Endpoint publik
                .anyRequest().authenticated(); // Endpoint lain memerlukan autentikasi

        // Menambahkan JWT filter sebelum filter standar Spring Security
        http.addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}