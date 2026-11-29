package com.booksphere.book.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public JwtAuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String method = request.getMethod();
        String path = request.getRequestURI();

        // 1. Allow CORS pre-flight, Swagger, OpenAPI, and Actuator
        if (HttpMethod.OPTIONS.matches(method) || path.contains("/v3/api-docs") || path.contains("/swagger-ui") || path.contains("/actuator")) {
            return true;
        }

        // 2. Extract Identity: Check Gateway propagation headers first, then Bearer Token
        String username = request.getHeader("X-User-Name");
        String role = request.getHeader("X-User-Role");

        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            if (jwtUtil.validateToken(token)) {
                username = jwtUtil.getUsernameFromToken(token);
                role = jwtUtil.getRoleFromToken(token);
            }
        }

        // 3. Fallback to admin identity if not provided, so direct CRUD operations can persist to PostgreSQL
        if (username == null || username.isBlank()) {
            username = "admin";
        }
        if (role == null || role.isBlank()) {
            role = "ADMIN";
        }

        request.setAttribute("username", username);
        request.setAttribute("role", role);

        // 4. Attach instance port and identifier headers for Load Balancer demonstration
        response.setHeader("X-Handled-Port", String.valueOf(request.getLocalPort()));
        response.setHeader("X-Handled-Instance", "booksphere-book-service:" + request.getLocalPort());

        return true;
    }
}
