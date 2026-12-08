package fr.henouille.barouk.sheets;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;


@Repository
@RequiredArgsConstructor 
public class GoogleSheetsRepository {

  private final GoogleSheetsClientService googleSheetsClientService;
  
  public List<List<Object>> readSheet(String accessToken, String spreadsheetId, String range) throws GeneralSecurityException, IOException {
    final var sheets = googleSheetsClientService.createSheetsClient(accessToken);
    final var valueRange = sheets.spreadsheets()
      .values()
      .get(spreadsheetId, range)
      .execute();
    return valueRange.getValues(); 
  }

} 
