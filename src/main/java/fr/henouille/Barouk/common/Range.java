package fr.henouille.barouk.common;

import java.util.Optional;

import lombok.Builder;
import lombok.Data;

@Data
@Builder 
public class Range {
  private Optional<Integer> start;
  private Optional<Integer> end;

  public static Range fromRange(String range) {
    final var parts = range.split("-", -1);
    final var start = readValue(parts, 0); 
    final var end = readValue(parts, 1);

    return new Range.RangeBuilder()
      .start(start)
      .end(end)
      .build();
  }

  private static Optional<Integer> readValue(String[] parts, Integer index) {
    try {
      if (parts.length == 1) index = 0;
      return Optional.of(parts[index]).map(Integer::parseInt); 
    } catch (Exception _) {
      return Optional.empty();
    }
  }
}
