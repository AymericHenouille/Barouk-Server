package fr.henouille.Barouk.speech;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;

@RestController
@RequestMapping("/speeches")
@RequiredArgsConstructor 
public class SpeechController {

  private final SpeechService speechService;

  @GetMapping
  public ResponseEntity<List<Speech>> getSpeeches(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client) {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speeches = speechService.getAllSpeeches(accessToken);
    return ResponseEntity.ok(speeches);
  }

  @GetMapping(
    value = "/encoding-test",
    produces = "application/json;charset=UTF-8"
  )
  public Map<String, String> testEncoding() {
    return Map.of("name", "Stéphane");
  }

  @GetMapping("/{id}")
  public ResponseEntity<Speech> getSpeechById(@RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient client, @PathVariable String id) {
    final var accessToken = client.getAccessToken().getTokenValue();
    final var speech = speechService.getSpeechById(accessToken, id);
    return ResponseEntity.of(speech);
  }


}
