package com.djrink.backend.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
  return http.csrf(csrf->csrf.disable())
   .authorizeHttpRequests(auth->auth.requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
    .requestMatchers("/api/bookings","/actuator/health","/admin.html","/").permitAll()
    .requestMatchers("/api/admin/**").authenticated().anyRequest().denyAll())
   .httpBasic(Customizer.withDefaults()).build();
 }
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService adminUserDetailsService(@Value("${app.admin.username}") String username,@Value("${app.admin.password}") String password,PasswordEncoder encoder){
  if(username==null||username.isBlank()||password==null||password.length()<12) throw new IllegalStateException("Set ADMIN_USERNAME and an ADMIN_PASSWORD of at least 12 characters.");
  return new InMemoryUserDetailsManager(User.withUsername(username).password(encoder.encode(password)).roles("ADMIN").build());
 }
}
