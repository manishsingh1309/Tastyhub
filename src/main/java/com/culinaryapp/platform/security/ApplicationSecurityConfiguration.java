package com.culinaryapp.platform.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * Security configuration for the culinary management application.
 * Configures authentication, authorization, and security policies.
 * 
 * @author Manish Singh Chouhan
 */
@Configuration
@EnableWebSecurity
public class ApplicationSecurityConfiguration {

    /**
     * Configure security filter chain with custom rules.
     * @param httpSecurity the HTTP security object
     * @return configured security filter chain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain configureSecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            .authorizeHttpRequests(authz -> authz
                .requestMatchers(
                    new AntPathRequestMatcher("/"),
                    new AntPathRequestMatcher("/homepage"),
                    new AntPathRequestMatcher("/catalog"),
                    new AntPathRequestMatcher("/items/browse"),
                    new AntPathRequestMatcher("/find-us"),
                    new AntPathRequestMatcher("/about-us"),
                    new AntPathRequestMatcher("/authenticate"),
                    new AntPathRequestMatcher("/signin"),
                    new AntPathRequestMatcher("/register-account"),
                    new AntPathRequestMatcher("/static/**"),
                    new AntPathRequestMatcher("/css/**"),
                    new AntPathRequestMatcher("/js/**"),
                    new AntPathRequestMatcher("/images/**"),
                    new AntPathRequestMatcher("/JavaScript/**"),
                    new AntPathRequestMatcher("/Images/**"),
                    new AntPathRequestMatcher("/h2-console/**")
                ).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/management/**")).authenticated()
                .anyRequest().permitAll()
            )
            .formLogin(form -> form
                .loginPage("/authenticate")
                .permitAll()
            )
            .logout(logout -> logout
                .permitAll()
            )
            .csrf(csrf -> csrf
                .ignoringRequestMatchers(new AntPathRequestMatcher("/h2-console/**"))
            )
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );

        return httpSecurity.build();
    }
}
