package fr.henouille.barouk.speakers;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class SpeakerSheets {
  public String id;
  public String fullName; 
  public String congregation;
  public String phone;
  public String cellPhone;
  public String email;
  public String jwEmail;
  public String comment;
}
