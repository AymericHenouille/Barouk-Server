package fr.henouille.Barouk.speakers;

import java.util.List;
import java.util.ArrayList;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/speakers")
@RequiredArgsConstructor 
public class SpeakerController {

  private final SpeakerService speakerService;
  
  @GetMapping 
  public ResponseEntity<List<Speaker>> getAllSpeakers(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client) {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var list = new ArrayList<Speaker>();
    return ResponseEntity.ok(list);
  }

}
