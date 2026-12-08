package fr.henouille.barouk.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import lombok.Data;

@Configuration
@PropertySource(value = "classpath:barouk.properties", encoding = "UTF-8")
@ConfigurationProperties(prefix = "app.speech")
@Data
public class BaroukSpeechesConfiguration {
  private String spreadsheetId;
  private String range;
  private String id;
  private String title;
  private String speakers;
}
