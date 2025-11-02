package com.example.archi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.example.archi.services.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        return new UserDetailsServiceImpl(); // Use your UserDetailsService implementation
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF (only for development/testing; reconsider for production)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/signup", "/403","/","/client-dashboard","/voitures/**","/catalogue","/voiture-details","/style/**", "/images/**").permitAll()
                        .requestMatchers("/commandes").hasRole("AGENT_COMMERCIAL")
                        .requestMatchers("/marketing-dashboard").hasRole("RESPONSABLE_MARKETING")
                        .requestMatchers("/test-dashboard").hasRole("AGENT_TEST")
                        .requestMatchers("/client-dashboard","/effectuer-commande","/effectuer-reservation","/reservation-success").hasRole("CLIENT")
                        
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler(customAuthenticationSuccessHandler())
                        .permitAll())
                        
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/client-dashboard")
                        .permitAll());

        return http.build();
    }

   

    @Bean
    public AuthenticationSuccessHandler customAuthenticationSuccessHandler() {
        return (request, response, authentication) -> {
            String redirectUrl = "/login?error";
            var authorities = authentication.getAuthorities();

            for (var authority : authorities) {
                switch (authority.getAuthority()) {
                    case "ROLE_AGENT_COMMERCIAL":
                        redirectUrl = "/commandes";
                        break;
                    case "ROLE_RESPONSABLE_MARKETING":
                        redirectUrl = "/marketing-dashboard";
                        break;
                    case "ROLE_AGENT_TEST":
                        redirectUrl = "/test-dashboard";
                        break;
                    case "ROLE_CLIENT":
                        redirectUrl = "/client-dashboard";
                        break;
                }
            }
            if (redirectUrl.equals("/login?error")) {
                redirectUrl = "/catalogue"; // Set the default redirect to catalogue
            }
            response.sendRedirect(redirectUrl);
        };
    }
}
