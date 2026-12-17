package fr.henouille.barouk.speakers;

import java.util.List;
import java.io.IOException;
import java.security.GeneralSecurityException;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fr.henouille.barouk.security.GoogleOAuth2Service;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/speakers")
@RequiredArgsConstructor 
public class SpeakerController {

  private final GoogleOAuth2Service googleOAuth2Service;
  private final SpeakerService speakerService;
  
  @GetMapping 
  public ResponseEntity<List<Speaker>> getAllSpeakers(
    Authentication authentication, 
    @RequestParam(required = false) String search,
    @RequestParam(required = false) String congregation
  ) throws GeneralSecurityException, IOException {
    final var principalName = authentication.getName();
    final var accessToken = googleOAuth2Service.getAccessToken(principalName);
    final var filter = SpeakerFilter.createFilter(search, congregation);
    final var speakers = speakerService.findSpeakersByFilter(accessToken, filter);
    return ResponseEntity.ok(speakers);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Speaker> getSpeakerById(Authentication authentication, @PathVariable String id) throws GeneralSecurityException, IOException {
    final var principalName = authentication.getName();
    final var accessToken = googleOAuth2Service.getAccessToken(principalName);
    final var speaker = speakerService.findSpeakerById(accessToken, id);
    return ResponseEntity.of(speaker);
  }

}
