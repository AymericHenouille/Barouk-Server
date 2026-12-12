package fr.henouille.barouk.speakers;

import java.util.List;
import java.io.IOException;
import java.security.GeneralSecurityException;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/speakers")
@RequiredArgsConstructor 
public class SpeakerController {

  private final SpeakerService speakerService;
  
  @GetMapping 
  public ResponseEntity<List<Speaker>> getAllSpeakers(
    @RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client
  ) throws GeneralSecurityException, IOException {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speakers = speakerService.findAllSpeakers(accessToken);
    return ResponseEntity.ok(speakers);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Speaker> getSpeakerById(
    @RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client,
    @PathVariable String id
  ) throws GeneralSecurityException, IOException {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speaker = speakerService.findSpeakerById(accessToken, id);
    return ResponseEntity.of(speaker);
  }

}
