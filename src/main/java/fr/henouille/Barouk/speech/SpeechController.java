package fr.henouille.barouk.speech;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RestController;

import fr.henouille.barouk.speakers.Speaker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;

@RestController
@RequestMapping("/speeches")
@RequiredArgsConstructor 
public class SpeechController {

  private final SpeechService speechService;

  @GetMapping
  public ResponseEntity<List<Speech>> getSpeeches(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client) throws GeneralSecurityException, IOException {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speeches = speechService.getAllSpeeches(accessToken);
    return ResponseEntity.ok(speeches);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Speech> getSpeechById(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client, @PathVariable String id) throws GeneralSecurityException, IOException {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speech = speechService.getSpeechById(accessToken, id);
    return ResponseEntity.of(speech);
  }

  @GetMapping("/{id}/speakers")
  public ResponseEntity<List<Speaker>> getSpeakersBySpeechId(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client, @PathVariable String id) throws GeneralSecurityException, IOException {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speech = speechService.getSpeechById(accessToken, id);
    final var speakers = speech.map(Speech::getSpeakers);
    return ResponseEntity.of(speakers);
  }

}
