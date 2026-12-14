package fr.henouille.barouk.sheets;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;

@Service
public class GoogleSheetsClientService {

  private final String appName;

  public GoogleSheetsClientService(
    @Value("${spring.application.name:Barouk}")
    String appName
  ) {
    this.appName = appName;
  }

  public Sheets createSheetsClient(String accessToken) throws GeneralSecurityException, IOException {
    final var transport = GoogleNetHttpTransport.newTrustedTransport();
    final var factory = GsonFactory.getDefaultInstance();
    final var token = new AccessToken(accessToken, null);
    final var credential = GoogleCredentials.create(token);
    final var adapter = new HttpCredentialsAdapter(credential);
    return new Sheets.Builder(transport, factory, adapter)
      .setApplicationName(appName)
      .build();
  }

}
