package fr.henouille.Barouk.configuration;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RangeReader {

  private String range;

  public List<Object> readRange(List<Object> objects) {
    final var parts = range.trim().split("-", -1);

    final int startIndex;
    final int endIndex;

    if (parts.length == 1) {
      startIndex = Integer.parseInt(parts[0]);
      endIndex = startIndex;
    } else if (parts.length == 2) {
      startIndex = parts[0].isEmpty() ? 0 : Integer.parseInt(parts[0]);
      endIndex = parts[1].isEmpty() ? objects.size() - 1 : Integer.parseInt(parts[1]);
    } else {
      throw new IllegalArgumentException("Invalid range: " + range);
    }

    return objects.subList(startIndex, endIndex + 1);
  }

}
