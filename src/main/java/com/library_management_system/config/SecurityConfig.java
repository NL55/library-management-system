package com.library_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    /*
     * SecurityFilterChain means:
     * Every request must pass through this security checking chain
     * before it reaches Controller.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            /*
             * CSRF is disabled here because we are building REST APIs,
             * not browser form-based applications.
             */
            .csrf(csrf -> csrf.disable())

            /*
             * Authorization rules:
             * Here we decide who can access which API.
             */
            .authorizeHttpRequests(auth -> auth

                /*
                 * Swagger should be open.
                 * Otherwise we cannot see API documentation.
                 */
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**"
                ).permitAll()

                /*
                 * Anyone can view books.
                 */
                .requestMatchers(HttpMethod.GET, "/books/**").permitAll()

                /*
                 * Only ADMIN can create books.
                 */
                .requestMatchers(HttpMethod.POST, "/books/**").hasRole("ADMIN")

                /*
                 * Only ADMIN can update books.
                 */
                .requestMatchers(HttpMethod.PUT, "/books/**").hasRole("ADMIN")

                /*
                 * Only ADMIN can delete books.
                 */
                .requestMatchers(HttpMethod.DELETE, "/books/**").hasRole("ADMIN")

                /*
                 * Borrow APIs need login.
                 * USER and ADMIN both can borrow/return.
                 */
                .requestMatchers("/borrow/**").hasAnyRole("USER", "ADMIN")

                /*
                 * Any other request must be logged in.
                 */
                .anyRequest().authenticated()
            )

            /*
             * Basic authentication means:
             * Postman/browser asks username and password.
             * This is temporary before JWT.
             */
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    /*
     * Temporary users.
     * Real project later will load users from database.
     */
    @Bean
    public InMemoryUserDetailsManager users() {

        UserDetails admin = User
                .withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        UserDetails user = User
                .withUsername("naresh")
                .password("{noop}user123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }
}