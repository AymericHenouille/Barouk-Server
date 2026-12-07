package fr.henouille.Barouk.speech;

import java.util.List;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor 
@Builder 
public class Speech {
  private final String id;
  private final String title;
  private final List<String> speakers;
}
