package fr.henouille.barouk.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import lombok.Data;

@Configuration 
@PropertySource(value = "classpath:barouk.properties", encoding = "UTF-8")
@ConfigurationProperties(prefix = "app.speaker")
@Data 
public class BaroukSpeakersConfiguration {
  private String spreadsheetId;
  private String range;
  private String fullName;
  private String congregation;
  private String phone;
  private String cellPhone;
  private String email;
  private String jwEmail;
  private String comment;
}
