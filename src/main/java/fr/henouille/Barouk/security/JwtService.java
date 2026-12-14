package fr.henouille.barouk.security;

import java.time.Duration;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service 
public class JwtService {

  private final JwtEncoder encoder;
  private final String issuer;
  private final Duration expiration;

  public JwtService(
    JwtEncoder encoder,
    @Value("${barouk.jwt.issuer}")
    String issuer,
    @Value("${barouk.jwt.expiration}")
    Duration expiration
  ) {
    this.encoder = encoder;
    this.issuer = issuer;
    this.expiration = expiration;
  }

  public String generateToken(String principalName) {
    final var now = Instant.now();
    final var expiresAt = now.plus(expiration);
    final var claims = JwtClaimsSet.builder()
      .issuer(issuer)
      .subject(principalName)
      .issuedAt(now)
      .expiresAt(expiresAt)
      .build();
    final var parameters = JwtEncoderParameters.from(claims);
    return encoder.encode(parameters).getTokenValue();
  }

}
