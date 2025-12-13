package com.linktic.inventory.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

/**
 * Spring Security configuration for the application.
 * <p>
 * This configuration secures all application endpoints using
 * API Key authentication while allowing unrestricted access
 * to Swagger-related endpoints for API documentation and testing.
 * </p>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Expected API Key value loaded from application configuration.
     * <p>
     * This value is compared against the {@code X-API-KEY} header
     * sent in incoming HTTP requests.
     * </p>
     */
    @Value("${security.api-key}")
    private String expectedApiKey;

    /**
     * Defines the security filter chain for HTTP requests.
     * <p>
     * Configuration details:
     * <ul>
     *   <li>CSRF protection is disabled (suitable for stateless REST APIs).</li>
     *   <li>Swagger and OpenAPI endpoints are publicly accessible.</li>
     *   <li>HTTP OPTIONS requests are permitted (CORS preflight support).</li>
     *   <li>All other endpoints require authentication via API Key.</li>
     *   <li>Custom {@link ApiKeyFilter} is executed before the
     *       {@link BasicAuthenticationFilter}.</li>
     * </ul>
     * </p>
     *
     * @param http the {@link HttpSecurity} configuration object
     * @return the configured {@link SecurityFilterChain}
     * @throws Exception if a security configuration error occurs
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-resources/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(apiKeyFilter(), BasicAuthenticationFilter.class)
                .build();
    }

    @Bean
    public ApiKeyFilter apiKeyFilter() {
        return new ApiKeyFilter(expectedApiKey);
    }
}

