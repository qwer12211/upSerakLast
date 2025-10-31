package com.example.pw4.config;

import com.example.pw4.model.User;
import com.example.pw4.repository.UserRepository;
import com.example.pw4.security.JwtAuthenticationFilter;
import com.example.pw4.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig {

        @Autowired
        private UserRepository userRepository;

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder(8);
        }

        @Bean
        public UserDetailsService userDetailsService() {
                return new CustomUserDetailsService();
        }

        @Bean
        public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
                        PasswordEncoder passwordEncoder) {
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
                provider.setUserDetailsService(userDetailsService);
                provider.setPasswordEncoder(passwordEncoder);
                return provider;
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http,
                        AuthenticationProvider authenticationProvider,
                        JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
                http
                                .authenticationProvider(authenticationProvider)
                                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                                .authorizeHttpRequests(authz -> authz
                                                // Публичные ресурсы
                                                .requestMatchers("/login", "/login-success", "/register", "/style.css",
                                                                "/", "/swagger-ui/**", "/v3/api-docs/**", "/api-docs/**")
                                                .permitAll()
                                                // API аутентификации доступно всем
                                                .requestMatchers("/api/auth/**").permitAll()
                                                // Health check доступен всем
                                                .requestMatchers("/api/health").permitAll()
                                                // Админские API - только для админов
                                                .requestMatchers("/api/users/**", "/api/roles/**").hasAuthority("ADMIN")
                                                // Остальные API требуют аутентификации
                                                .requestMatchers("/api/**").hasAnyAuthority("USER", "ADMIN", "MANAGER")
                                                // Админские страницы - только для админов
                                                .requestMatchers("/admin/**", "/users/**", "/roles/**", "/audit/**")
                                                .hasAuthority("ADMIN")
                                                // Менеджерские страницы - для менеджеров и админов
                                                .requestMatchers("/manager/**").hasAnyAuthority("MANAGER", "ADMIN")
                                                // Пользовательские страницы - для всех аутентифицированных
                                                .requestMatchers("/catalog/**", "/cart/**", "/checkout/**", "/my-orders/**")
                                                .hasAnyAuthority("USER", "MANAGER", "ADMIN")
                                                // Просмотр товаров - для всех аутентифицированных
                                                .requestMatchers("/products")
                                                .hasAnyAuthority("USER", "MANAGER", "ADMIN")
                                                // Управление товарами, категориями, брендами - только для менеджеров и админов
                                                .requestMatchers("/products/**", "/categories/**", "/brands/**",
                                                                "/carts/**", "/cart-items/**", "/order-items/**")
                                                .hasAnyAuthority("MANAGER", "ADMIN")
                                                // Управление заказами - только для менеджеров и админов
                                                .requestMatchers("/orders/**").hasAnyAuthority("MANAGER", "ADMIN")
                                                // Дашборд доступен всем аутентифицированным
                                                .requestMatchers("/dashboard").hasAnyAuthority("USER", "MANAGER", "ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .defaultSuccessUrl("/login-success")
                                                .failureUrl("/login?error=true")
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutUrl("/logout")
                                                .logoutSuccessUrl("/login?logout=true")
                                                .permitAll())
                                .sessionManagement(session -> session
                                                .invalidSessionUrl("/login?expired=true")
                                                .sessionFixation().migrateSession()
                                                .maximumSessions(1)
                                                .maxSessionsPreventsLogin(false))
                                .csrf(csrf -> csrf.disable());
                return http.build();
        }
}
