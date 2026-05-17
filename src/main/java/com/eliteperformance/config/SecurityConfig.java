package com.eliteperformance.config;

import com.eliteperformance.repository.EmployeeRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public SecurityConfig(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()

                .requestMatchers("/performances/calculate").hasAnyRole("MANAGER", "ADMIN")
                .requestMatchers("/performances/all-bonuses").hasRole("ADMIN")
                .requestMatchers("/performances/my-bonuses").authenticated()
                .anyRequest().authenticated()
            )
            .addFilterBefore(new EmployeeAuthFilter(employeeRepository),
                             UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /**
     * Header-based authentication filter (no JWT).
     * Reads X-Employee-Id header, looks up employee in DB,
     * and sets Spring Security context with proper ROLE_.
     */
    static class EmployeeAuthFilter extends OncePerRequestFilter {

        private final EmployeeRepository repo;

        EmployeeAuthFilter(EmployeeRepository repo) {
            this.repo = repo;
        }

        @Override
        protected void doFilterInternal(HttpServletRequest req,
                                        HttpServletResponse res,
                                        FilterChain chain) throws ServletException, IOException {

            String employeeIdHeader = req.getHeader("X-Employee-Id");

            if (employeeIdHeader != null && !employeeIdHeader.isBlank()) {
                try {
                    Long employeeId = Long.parseLong(employeeIdHeader.trim());
                    repo.findById(employeeId).ifPresent(employee -> {
                        // Store employee info in request attributes for controller use
                        req.setAttribute("employeeId", employee.getEmployeeId());
                        req.setAttribute("employeeRole", employee.getRole());
                        req.setAttribute("employeeName", employee.getName());

                        // Set Spring Security authentication with role
                        // Role in DB: EMPLOYEE / MANAGER / ADMIN
                        // Spring Security expects ROLE_ prefix
                        String springRole = "ROLE_" + employee.getRole();
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        employee.getName(),
                                        null,
                                        Collections.singletonList(new SimpleGrantedAuthority(springRole))
                                );
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    });
                } catch (NumberFormatException ignored) {
                    // Invalid header value — treat as unauthenticated
                }
            }

            chain.doFilter(req, res);
        }
    }
}
