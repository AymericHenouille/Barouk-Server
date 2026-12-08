package fr.henouille.barouk.speakers;

import lombok.Builder;
import lombok.Data;

@Data 
@Builder 
public class Speaker {
  public String id;
  public String firstName; 
  public String lastName; 
  public String fullName;
  public String congregation;
  public String phone;
  public String cellPhone;
  public String email;
  public String jwEmail;
  public String comment;
}
