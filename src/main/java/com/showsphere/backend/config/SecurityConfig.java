package com.showsphere.backend.config;

import com.showsphere.backend.security.CustomUserDetailsService;
import com.showsphere.backend.security.JwtAuthenticationFilter;
import com.showsphere.backend.security.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Bean

    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) throws Exception {

        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(jwtService, userDetailsService);

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                // Public APIs
                .requestMatchers(HttpMethod.POST,
                        "/api/users",
                        "/api/auth/login"
                ).permitAll()

                // USER and ADMIN can view
                .requestMatchers(HttpMethod.GET,
                        "/api/movies/**",
                        "/api/theatres/**",
                        "/api/screens/**",
                        "/api/seats/**",
                        "/api/shows/**"
                ).hasAnyRole("USER", "ADMIN")

                // Only ADMIN can manage
                .requestMatchers(
                        "/api/movies/**",
                        "/api/theatres/**",
                        "/api/screens/**",
                        "/api/seats/**",
                        "/api/shows/**"
                ).hasRole("ADMIN")

                // User management
                .requestMatchers("/api/users/**")
                .hasRole("ADMIN")

                // Temporary restriction until ownership checks
                .requestMatchers(
                        "/api/bookings/**",
                        "/api/booking-seats/**",
                        "/api/payments/**"
                ).hasRole("ADMIN")

                .anyRequest().denyAll()
        )

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, exception) ->
                                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED))
                )


                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }

}
