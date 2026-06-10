package com.cootramixtol.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth


                        .requestMatchers("/api/auth/**").permitAll()

                        .requestMatchers("/api/tarifas/**")
                        .hasRole("GERENTE")

                        .requestMatchers("/api/asociados/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")
                        .requestMatchers("/api/conductores/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")
                        .requestMatchers("/api/vehiculos/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")
                        .requestMatchers("/api/afiliaciones/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")
                        .requestMatchers("/api/planillas/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")


                        .requestMatchers(HttpMethod.GET, "/api/despachos/**")
                        .hasAnyRole("GERENTE", "ASISTENTE", "ASOCIADO")
                        .requestMatchers(HttpMethod.POST, "/api/despachos/**")
                        .hasAnyRole("GERENTE", "ASISTENTE")


                        .anyRequest().authenticated()
                )

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(401);
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            Map<String, Object> body = new HashMap<>();
                            body.put("timestamp", LocalDateTime.now().toString());
                            body.put("status", 401);
                            body.put("mensaje", "No autorizado. Token inválido o expirado.");
                            new ObjectMapper().writeValue(response.getOutputStream(), body);
                        })

                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(403);
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            Map<String, Object> body = new HashMap<>();
                            body.put("timestamp", LocalDateTime.now().toString());
                            body.put("status", 403);
                            body.put("mensaje", "Acceso denegado. No tiene permisos para esta operación.");
                            new ObjectMapper().writeValue(response.getOutputStream(), body);
                        })
                )
                .addFilterBefore(jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}