package fr.henouille.barouk.speech;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import fr.henouille.barouk.common.FilterUtil;
import fr.henouille.barouk.speakers.SpeakerService;


@Service 
@RequiredArgsConstructor 
public class SpeechService {

  private final SpeechSheetsRepository speechSheetsRepository;
  private final SpeakerService speakerService;
  private final SpeechFactory speechFactory;

  public List<Speech> getSpeechesByFilter(String accessToken, SpeechFilter filter) throws GeneralSecurityException, IOException {
    return getAllSpeeches(accessToken)
      .filter(applyCongregationFilter(filter))
      .collect(Collectors.toList());
  }

  public Stream<Speech> getAllSpeeches(String accessToken) throws GeneralSecurityException, IOException {
    final var speakers = speakerService.findAllSpeakers(accessToken);
    return speechSheetsRepository.findAll(accessToken)
      .map((speech) -> speechFactory.createFromSpeechSheets(speech, speakers));
  }

  public Optional<Speech> getSpeechById(String accessToken, String speechId) throws GeneralSecurityException, IOException {
    final var speakers = speakerService.findAllSpeakers(accessToken);
    return speechSheetsRepository.findById(accessToken, speechId)
      .map((speech) -> speechFactory.createFromSpeechSheets(speech, speakers));
  }

  private Predicate<? super Speech> applyCongregationFilter(SpeechFilter filter) {
    return FilterUtil.<Speech>skipFilter(filter.getSearch(), speech -> {
      final var search = filter.getSearch().orElse("");
      return FilterUtil.contain(speech.getTitle(), search);
    });
  }

}
