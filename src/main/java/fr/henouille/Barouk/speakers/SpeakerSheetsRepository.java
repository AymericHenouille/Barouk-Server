package fr.henouille.barouk.speakers;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import fr.henouille.barouk.sheets.GoogleSheetsSpeakerRepository;


@Repository 
@RequiredArgsConstructor 
public class SpeakerSheetsRepository {
  
  private final GoogleSheetsSpeakerRepository googleSheetsSpeakerRepository;
  private final SpeakerSheetsFactory speakerSheetsFactory;

  public List<SpeakerSheets> findAll(String accessToken) throws GeneralSecurityException, IOException {
    final var indexer = new AtomicInteger(0);
    return googleSheetsSpeakerRepository.getSpeakersValues(accessToken).stream()
      .map((objects) -> speakerSheetsFactory.createFromValues(indexer.getAndIncrement(), objects))
      .collect(Collectors.toList());
  }

  public Optional<SpeakerSheets> findById(String accessToken, String id) throws GeneralSecurityException, IOException {
    return findAll(accessToken).stream()
      .filter((speaker) -> speaker.getId().equals(id))
      .findFirst();
  }

}
