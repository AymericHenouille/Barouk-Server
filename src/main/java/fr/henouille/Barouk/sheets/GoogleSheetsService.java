package fr.henouille.Barouk.sheets;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

@Service
public class GoogleSheetsService {

  private Sheets createSheetsClient(String accessToken) throws GeneralSecurityException, IOException {
    final var transport = GoogleNetHttpTransport.newTrustedTransport();
    final var factory = GsonFactory.getDefaultInstance();
    final var token = new AccessToken(accessToken, null);
    final var credential = GoogleCredentials.create(token);
    final var adapter = new HttpCredentialsAdapter(credential);
    return new Sheets.Builder(transport, factory, adapter)
      .setApplicationName("Barouk")
      .build();
  }
  
  public List<List<Object>> readSheet(String accessToken, String spreadsheetId, String range) throws GeneralSecurityException, IOException {
    final var sheets = createSheetsClient(accessToken);
    final var valueRange = sheets.spreadsheets()
      .values()
      .get(spreadsheetId, range)
      .execute();
    return valueRange.getValues(); 
  }

} 
