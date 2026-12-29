package com.momessagng.springsecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class MySecurityConfig {
    // 1. Password encryption
    // Creates a password encoder to encrypt passwords.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    // 2. Create user in application memory
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails user = User.withUsername("mohan")
                .password(passwordEncoder.encode("singh"))
                .roles("READ", "ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user);
    }
    // 3. Configures authentication and authorization rules
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .httpBasic(basic -> {})
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/**").hasRole("READ")
                        .requestMatchers("/api/v2/**").hasRole("ADMIN")
                       //.anyRequest().authenticated()
                );
        return http.build();
    }
};
