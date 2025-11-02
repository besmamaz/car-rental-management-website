package com.example.archi.config;

import java.io.IOException;
import java.util.Collection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException {
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        // Redirect based on role
        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();
            switch (role) {
                case "ROLE_AGENT_COMMERCIAL": // Adjusted for Spring Security's format
                    response.sendRedirect("/agent-dashboard");
                    return;
                case "ROLE_RESPONSABLE_MARKETING":
                    response.sendRedirect("/marketing-dashboard");
                    return;
                case "ROLE_AGENT_TEST":
                    response.sendRedirect("/test-dashboard");
                    return;
                case "ROLE_CLIENT":
                    response.sendRedirect("/client-dashboard");
                    return;
                default:
                    response.sendRedirect("/login?error");
                    return;
            }
        }
    }
}
