package fr.henouille.Barouk.speech;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import fr.henouille.Barouk.sheets.GoogleSheetSpeecheService;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class SpeechService {

  private final GoogleSheetSpeecheService googleSheetSpeecheService;
  private final SpeechMapper mapper;

  public List<Speech> getAllSpeeches(String accessToken) {
    return googleSheetSpeecheService.getSpeechesValues(accessToken)
      .stream()
      .map(mapper::mapSpeech)
      .collect(Collectors.toList());
  }

  public Optional<Speech> getSpeechById(String accessToken, String speechId) {
    return getAllSpeeches(accessToken)
      .stream()
      .filter((speech) -> speech.getId().equals(speechId))
      .findFirst();
  }

}
