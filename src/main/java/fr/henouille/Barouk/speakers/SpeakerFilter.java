package fr.henouille.barouk.speakers;

import java.util.Optional;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class SpeakerFilter {
  private Optional<String> search;
  private Optional<String> congregation;

  public static SpeakerFilter createFilter(String search, String congregation) {
    return SpeakerFilter.builder()
      .search(Optional.ofNullable(search))
      .congregation(Optional.ofNullable(congregation))
      .build();
  }
}
