package fr.henouille.barouk.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

@Configuration
public class JwtConfiguration {

  @Bean
  public JwtEncoder jwtEncoder(
    @Value("${spring.security.oauth2.resourceserver.jwt.public-key-location}")
    RSAPublicKey publicKey,
    @Value("${barouk.jwt.private-key-location}")
    RSAPrivateKey privateKey
  ) {
    return NimbusJwtEncoder.withKeyPair(publicKey, privateKey).build();
  }

  @Bean
  public JwtDecoder jwtDecoder(
    @Value("${spring.security.oauth2.resourceserver.jwt.public-key-location}")
    RSAPublicKey publicKey,
    @Value("${barouk.jwt.issuer}")
    String issuer
  ) {
    final var validator = JwtValidators.createDefaultWithIssuer(issuer);
    final var decoder = NimbusJwtDecoder
      .withPublicKey(publicKey) 
      .build();

    decoder.setJwtValidator(validator);

    return decoder;
  }

}
