package fr.henouille.barouk.sheets;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import fr.henouille.barouk.configuration.BaroukSpeechesConfiguration;

@Repository  
@RequiredArgsConstructor 
public class GoogleSheetsSpeechRepository {

  private final GoogleSheetsRepository googleSheetsRepository;
  private final BaroukSpeechesConfiguration baroukSpeechesConfiguration;

  public List<List<Object>> getSpeechesValues(String accessToken) throws GeneralSecurityException, IOException {
    final var spreadsheetId = baroukSpeechesConfiguration.getSpreadsheetId();
    final var range = baroukSpeechesConfiguration.getRange();
    return googleSheetsRepository.readSheet(accessToken, spreadsheetId, range);
  }

}
