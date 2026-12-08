package fr.henouille.barouk.speech;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import fr.henouille.barouk.speakers.SpeakerService;


@Service 
@RequiredArgsConstructor 
public class SpeechService {

  private final SpeechSheetsRepository speechSheetsRepository;
  private final SpeakerService speakerService;
  private final SpeechFactory speechFactory;

  public List<Speech> getAllSpeeches(String accessToken) throws GeneralSecurityException, IOException {
    final var speakers = speakerService.findAllSpeakers(accessToken);
    return speechSheetsRepository.findAll(accessToken).stream()
      .map((speech) -> speechFactory.createFromSpeechSheets(speech, speakers))
      .collect(Collectors.toList());
  }

  public Optional<Speech> getSpeechById(String accessToken, String speechId) throws GeneralSecurityException, IOException {
    final var speakers = speakerService.findAllSpeakers(accessToken);
    return speechSheetsRepository.findById(accessToken, speechId)
      .map((speech) -> speechFactory.createFromSpeechSheets(speech, speakers));
  }

}
