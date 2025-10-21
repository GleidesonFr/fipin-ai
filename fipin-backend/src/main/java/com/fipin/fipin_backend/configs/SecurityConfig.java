package com.fipin.fipin_backend.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fipin.fipin_backend.filters.JwtAuthFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Autowired
    private final JwtAuthFilter jwtAuthFilter;

    @Autowired
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity.csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth -> auth
        .requestMatchers("/auth/**").permitAll()
        .requestMatchers(HttpMethod.POST, "/courses/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.PUT, "/courses/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.DELETE, "/courses/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.GET, "/courses/**").permitAll()
        .requestMatchers(HttpMethod.POST, "/disciplines/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.PUT, "/disciplines/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.DELETE, "/disciplines/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.GET, "/disciplines/**").permitAll()
        .anyRequest().authenticated())
        .sessionManagement(session -> session
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authenticationProvider(authenticationProvider)
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return
         httpSecurity.build();
    }


}
