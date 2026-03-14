package com.duoc.seguridadcalidad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/", "/home", "/login", "/login.css", "/style.css").permitAll()
                        .requestMatchers("/patients/**").hasAnyRole("RECEPCION", "ADMIN")
                        .requestMatchers("/appointments/**").hasAnyRole("VETERINARIO", "ADMIN")
                        .anyRequest().authenticated())
                .formLogin((form) -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll())
                .logout((logout) -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll());

        return http.build();
    }

    @Bean
    @Description("Usuarios en memoria para la actividad de Spring Security")
    public UserDetailsService users() {
        UserDetails recepcion = User.builder()
                .username("recepcion")
                .password(passwordEncoder().encode("recepcion123"))
                .roles("RECEPCION")
                .build();

        UserDetails veterinario = User.builder()
                .username("veterinario")
                .password(passwordEncoder().encode("veterinario123"))
                .roles("VETERINARIO")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN", "RECEPCION", "VETERINARIO")
                .build();

        return new InMemoryUserDetailsManager(recepcion, veterinario, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
