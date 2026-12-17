package fr.henouille.barouk.speech;

import java.util.Optional;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SpeechFilter {
  private Optional<String> search;

  public static SpeechFilter createSpeechFilter(String search) {
    return SpeechFilter.builder()
      .search(Optional.ofNullable(search))
      .build();
  }

}
