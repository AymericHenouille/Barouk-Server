package fr.henouille.Barouk.speakers;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class Speaker {
  public String id;
  public String firstName; 
  public String lastName; 
  public String congregation;
  public String phone;
  public String celPhone;
  public String email;
  public String jwEmail;
  public String comment;
}
