package fr.henouille.barouk.speech;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import fr.henouille.barouk.sheets.GoogleSheetsSpeechRepository;

@Repository
@RequiredArgsConstructor 
public class SpeechSheetsRepository {

  private final GoogleSheetsSpeechRepository googleSheetsSpeechRepository;
  private final SpeechSheetsFactory speechSheetsFactory;

  public List<SpeechSheets> findAll(String accessToken) throws GeneralSecurityException, IOException {
    return googleSheetsSpeechRepository.getSpeechesValues(accessToken).stream()
      .map(speechSheetsFactory::createSpeechSheets)
      .collect(Collectors.toList());
  }

  public Optional<SpeechSheets> findById(String accessToken, String id) throws GeneralSecurityException, IOException {
    return findAll(accessToken).stream()
      .filter((speech) -> speech.getId().equals(id))
      .findFirst();
  }

}
