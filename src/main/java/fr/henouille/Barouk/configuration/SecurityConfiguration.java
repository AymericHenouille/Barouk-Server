package fr.henouille.barouk.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import fr.henouille.barouk.security.CliAuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

  @Bean
  @Order(1)
  public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
    return http.securityMatcher("/speakers/**", "/speeches/**", "/auth/cli/token")
      .authorizeHttpRequests(request -> request
        .requestMatchers(HttpMethod.POST, "/auth/cli/token").permitAll()
        .anyRequest().authenticated())
      .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .csrf(AbstractHttpConfigurer::disable)
      .oauth2ResourceServer(server -> server.jwt(Customizer.withDefaults()))
      .build();
  }
  
  @Bean
  public SecurityFilterChain oauth2SecurityFilterChain(HttpSecurity http, CliAuthenticationSuccessHandler successHandler) throws Exception {
    return http.authorizeHttpRequests(request -> request
        .requestMatchers("/auth/cli/start", "/error").permitAll()
        .anyRequest().authenticated())
      .oauth2Login(oauth2 -> oauth2.successHandler(successHandler))
      .build();
  }

}
