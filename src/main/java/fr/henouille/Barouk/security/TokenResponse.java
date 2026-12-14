package fr.henouille.barouk.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;

@Data 
@AllArgsConstructor 
@Builder 
public class TokenResponse {
  public String accessToken;
}
