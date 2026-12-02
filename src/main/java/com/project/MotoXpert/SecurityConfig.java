package com.project.MotoXpert;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        return http

            .csrf(customizer -> customizer.disable())

            .authorizeHttpRequests(request -> request

                .requestMatchers(
                    "/login.html",
                    "/signin.html",
                    "/style.css",
                    "/script.js"
                ).permitAll()

                .requestMatchers("/admin/**").hasRole("ADMIN")

                .requestMatchers("/users/**")
                .hasAnyRole("ADMIN", "USERS")

                .requestMatchers("/public/**").permitAll()

                .anyRequest().authenticated()
            )

            .formLogin(form -> form

                .loginPage("/login.html")

                .loginProcessingUrl("/login")

                .defaultSuccessUrl("/index.html", true)
                
                .failureUrl("/signin.html")

                .permitAll()
            )

            .authenticationProvider(authenticationprovider(
                null, null
            ))

            .build();
    }

    @Bean
    public AuthenticationProvider authenticationprovider(
            MyUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}