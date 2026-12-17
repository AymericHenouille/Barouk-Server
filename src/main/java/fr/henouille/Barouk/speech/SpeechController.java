package fr.henouille.barouk.speech;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RestController;

import fr.henouille.barouk.security.GoogleOAuth2Service;
import fr.henouille.barouk.speakers.Speaker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/speeches")
@RequiredArgsConstructor 
public class SpeechController {

  private final GoogleOAuth2Service googleOAuth2Service;
  private final SpeechService speechService;

  @GetMapping
  public ResponseEntity<List<Speech>> getSpeeches(
    Authentication authentication,
    @RequestParam(required = false) String search
  ) throws GeneralSecurityException, IOException {
    final var principalName = authentication.getName();
    final var accessToken = googleOAuth2Service.getAccessToken(principalName);
    final var filter = SpeechFilter.createSpeechFilter(search);
    final var speeches = speechService.getAllSpeeches(accessToken).collect(Collectors.toList());
    return ResponseEntity.ok(speeches);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Speech> getSpeechById(Authentication authentication, @PathVariable String id) throws GeneralSecurityException, IOException {
    final var principalName = authentication.getName();
    final var accessToken = googleOAuth2Service.getAccessToken(principalName);
    final var speech = speechService.getSpeechById(accessToken, id);
    return ResponseEntity.of(speech);
  }

  @GetMapping("/{id}/speakers")
  public ResponseEntity<List<Speaker>> getSpeakersBySpeechId(Authentication authentication, @PathVariable String id) throws GeneralSecurityException, IOException {
    final var principalName = authentication.getName();
    final var accessToken = googleOAuth2Service.getAccessToken(principalName);
    final var speech = speechService.getSpeechById(accessToken, id);
    final var speakers = speech.map(Speech::getSpeakers);
    return ResponseEntity.of(speakers);
  }

}
