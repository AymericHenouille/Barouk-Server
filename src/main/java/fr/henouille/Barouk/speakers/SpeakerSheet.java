package fr.henouille.Barouk.speakers;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class SpeakerSheet {
  public String id;
  public String fullName; 
  public String congregation;
  public String phone;
  public String celPhone;
  public String email;
  public String jwEmail;
  public String comment;
}
