package fr.henouille.barouk.security;

import java.time.Instant;

import lombok.Data;
import lombok.Builder;

@Data 
@Builder
public class CliLoginRequest {
  private final String codeChallenge;
  private final Integer port;
  private final String state;
  private final Instant expiresAt;
}
