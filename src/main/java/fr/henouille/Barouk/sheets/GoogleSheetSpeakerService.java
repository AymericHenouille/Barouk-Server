package fr.henouille.Barouk.sheets;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.henouille.Barouk.configuration.BaroukSpeechesConfiguration;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class GoogleSheetSpeakerService {

  private final GoogleSheetsService googleSheetsService;
  private final BaroukSpeechesConfiguration baroukSpeechesConfiguration;

  public List<List<Object>> getSpeakersValues(String accessToken) {
    final var spreadsheetId = baroukSpeechesConfiguration.getSpreadsheetId();
    final var range = baroukSpeechesConfiguration.getRange();
    try {
      return googleSheetsService.readSheet(accessToken, spreadsheetId, range);
    } catch (GeneralSecurityException error) {
      return List.of();
    } catch (IOException error) {
      return List.of();
    }
  }
}
