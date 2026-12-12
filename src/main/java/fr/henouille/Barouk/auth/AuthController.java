package fr.henouille.barouk.auth;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import fr.henouille.barouk.security.GoogleOAuth2Service;

@RestController 
@RequestMapping("/auth")
@RequiredArgsConstructor 
public class AuthController {

  private final GoogleOAuth2Service googleOAuth2Service;

  @GetMapping("/me")
  public Map<String, Object> me(Authentication authentication) {
    final var principalName = authentication.getName();
    final var client = googleOAuth2Service.getOAuth2AuthorizedClient(principalName);
    return Map.of(
      "principalName", principalName,
      "authorized", client != null
    );
  }

}
