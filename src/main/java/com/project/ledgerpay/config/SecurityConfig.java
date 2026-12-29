package com.project.ledgerpay.config;


import com.project.ledgerpay.security.JWTAuthenticationProvider;
import com.project.ledgerpay.security.JWTUtil;
import com.project.ledgerpay.security.JwtValidationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public JWTAuthenticationProvider jwtAuthenticationProvider(JWTUtil jwtUtil, UserDetailsService userDetailsService){
        return new JWTAuthenticationProvider(jwtUtil, userDetailsService);
    }

    @Bean
    public AuthenticationManager authenticationManager(DaoAuthenticationProvider daoProvider,JWTAuthenticationProvider jwtProvider){
        return new ProviderManager(daoProvider, jwtProvider);
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception{
        http.csrf(csrf->csrf.disable())
                .sessionManagement(session->session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                        .authorizeHttpRequests(auth->auth
                                .requestMatchers("/api/auth/**","/api/health","/error",
                                        "/swagger-ui.html","/swagger-ui/**","/v3/api-docs/**").permitAll()
                                .anyRequest().authenticated())
                .exceptionHandling(ex-> ex
                        .authenticationEntryPoint((request, response,e)->{
                            response.setStatus(401);
                            response.setContentType("application/json");
                            response.getWriter().write("{\"status\":401,\"message\":\"Login required\"}");
                        }))
                .addFilterBefore(new JwtValidationFilter(authenticationManager), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
