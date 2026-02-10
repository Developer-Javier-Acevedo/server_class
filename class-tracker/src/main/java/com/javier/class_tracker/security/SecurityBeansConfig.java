package com.javier.class_tracker.security;

import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

@Configuration
public class SecurityBeansConfig {

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public JwtEncoder jwtEncoder(JwtProperties props) {
    SecretKey key = new SecretKeySpec(
        props.secret().getBytes(StandardCharsets.UTF_8),
        "HmacSHA256"
    );
    // ✅ Forma correcta en Spring Security moderno
    return NimbusJwtEncoder.withSecretKey(key).build();
  }

  @Bean
  public JwtDecoder jwtDecoder(JwtProperties props) {
    SecretKey key = new SecretKeySpec(
        props.secret().getBytes(StandardCharsets.UTF_8),
        "HmacSHA256"
    );
    return NimbusJwtDecoder.withSecretKey(key).build();
  }
}