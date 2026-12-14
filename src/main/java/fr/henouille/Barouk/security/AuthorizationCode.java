package fr.henouille.barouk.security;

import java.time.Instant;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class AuthorizationCode {
  private final String principalName;
  private final String codeChallenge;
  private final Instant expiredAt;
}
