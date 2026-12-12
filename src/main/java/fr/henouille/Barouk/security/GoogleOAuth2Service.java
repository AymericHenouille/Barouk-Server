package fr.henouille.barouk.security;

import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class GoogleOAuth2Service {

  private final OAuth2AuthorizedClientService oAuth2AuthorizedClientService;

  public OAuth2AuthorizedClient getOAuth2AuthorizedClient(String principalName) {
    return oAuth2AuthorizedClientService.loadAuthorizedClient("google", principalName);
  }

}
