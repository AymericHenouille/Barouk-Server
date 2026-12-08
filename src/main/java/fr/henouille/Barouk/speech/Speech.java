package fr.henouille.barouk.speech;

import java.util.List;

import lombok.Builder;
import lombok.Data;

import fr.henouille.barouk.speakers.Speaker;

@Data 
@Builder 
public class Speech {
  private String id;
  private String title;
  private List<Speaker> speakers;
}
