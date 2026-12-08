package fr.henouille.barouk.speech;

import java.util.List;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor 
@Builder 
public class SpeechSheets {
  private final String id;
  private final String title;
  private final List<String> speakers;
}
