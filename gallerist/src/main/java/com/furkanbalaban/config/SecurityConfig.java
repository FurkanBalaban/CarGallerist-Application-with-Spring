package com.furkanbalaban.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.furkanbalaban.jwt.JwtAuthenticationFilter;
import com.furkanbalaban.jwt.JwtService;

import jakarta.websocket.Session;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

	
	public static final String REGISTER = "/register";
	public static final String AUTHENTICATE = "/authenticate";
	public static final String REFRESH_TOKEN = "/refreshToken";
	
	@Autowired
	private AuthenticationProvider authenticationProvider;

	@Autowired
	private AuthenticationEntryPoint authenticationEntryPoint;
	
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
   http.csrf().disable()
   .authorizeHttpRequests(request-> request.requestMatchers(REGISTER,AUTHENTICATE,REFRESH_TOKEN).permitAll()
	.anyRequest()
	.authenticated())
   .exceptionHandling().authenticationEntryPoint(authenticationEntryPoint).and()
   .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authenticationProvider(authenticationProvider)
   .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
   
   		return http.build();
		

	}
	
	
}
