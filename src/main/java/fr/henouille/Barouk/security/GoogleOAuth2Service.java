package fr.henouille.barouk.security;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.core.OAuth2AuthorizationException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class GoogleOAuth2Service {

  private final OAuth2AuthorizedClientManager oAuth2AuthorizedClientManager;

  public OAuth2AuthorizedClient getOAuth2AuthorizedClient(String principalName) {
    final var request = OAuth2AuthorizeRequest.withClientRegistrationId("google").principal(principalName).build();   
    try {
      return oAuth2AuthorizedClientManager.authorize(request);
    } catch (OAuth2AuthorizationException exception) {
      if (exception.getError().getErrorCode().equals("invalid_grant"))
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Google reauthorization required");
      throw exception;
    }
  }

  public String getAccessToken(String principalName) {
    final var client = getOAuth2AuthorizedClient(principalName);
    if (client == null) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Google authorization required");
    final var accessToken = client.getAccessToken();
    final var now = Instant.now();
    final var expired = accessToken.getExpiresAt() == null || !accessToken.getExpiresAt().isAfter(now);
    if (expired) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Google authorization expired");
    return accessToken.getTokenValue();
  }

}
