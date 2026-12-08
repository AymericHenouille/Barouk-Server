package fr.henouille.barouk.sheets;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import fr.henouille.barouk.configuration.BaroukSpeakersConfiguration;

@Repository  
@RequiredArgsConstructor 
public class GoogleSheetsSpeakerRepository {

  private final GoogleSheetsRepository googleSheetsRepository;
  private final BaroukSpeakersConfiguration baroukSpeakersConfiguration;

  public List<List<Object>> getSpeakersValues(String accessToken) throws GeneralSecurityException, IOException {
    final var spreadsheetId = baroukSpeakersConfiguration.getSpreadsheetId();
    final var range = baroukSpeakersConfiguration.getRange();
    return googleSheetsRepository.readSheet(accessToken, spreadsheetId, range);
  }
}
