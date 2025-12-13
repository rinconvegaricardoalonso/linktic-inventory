package com.linktic.inventory.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Security filter that validates API Key authentication for incoming requests.
 * <p>
 * This filter intercepts all HTTP requests and verifies the presence and validity
 * of the API Key sent through the {@code X-API-KEY} request header.
 * </p>
 *
 * Requests targeting Swagger and OpenAPI documentation endpoints are explicitly
 * excluded from API Key validation to allow public access to API documentation.
 *
 * <p>
 * If the API Key is valid, an authenticated security context is created and the
 * request is allowed to proceed. Otherwise, the request is rejected with
 * an HTTP 401 (Unauthorized) response.
 * </p>
 */
public class ApiKeyFilter extends OncePerRequestFilter {

    /**
     * Expected API Key value used to validate incoming requests.
     * <p>
     * This value is typically injected from application configuration
     * (e.g., application.yaml).
     * </p>
     */
    private final String expectedApiKey;

    /**
     * Constructs a new {@link ApiKeyFilter} with the expected API Key.
     *
     * @param expectedApiKey the API Key value that incoming requests must match
     */
    public ApiKeyFilter(String expectedApiKey) {
        this.expectedApiKey = expectedApiKey;
    }

    /**
     * Performs API Key validation for each incoming HTTP request.
     *
     * @param request     the current HTTP request
     * @param response    the current HTTP response
     * @param filterChain the filter chain for request processing
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs while handling the request
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
        if (path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/swagger-resources")
                || path.startsWith("/webjars")
                || path.equals("/error")) {

            filterChain.doFilter(request, response);
            return;
        }

        String apiKey = request.getHeader("X-API-KEY");

        if (apiKey == null || !apiKey.equals(expectedApiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or missing API Key");
            return;
        }

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken("internal-service", null, List.of());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
}

