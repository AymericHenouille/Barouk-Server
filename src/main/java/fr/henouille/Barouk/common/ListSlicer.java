package fr.henouille.barouk.common;

import java.util.List;

import lombok.Data;

@Data 
public class ListSlicer {
  
  private final Range range;

  public <T> List<T> slice(List<T> list) {
    final var start = range.getStart()
      .orElse(0); 
    final var end = range.getEnd()
      .map((value) -> value + 1)
      .orElse(list.size());
    try {
      return list.subList(start, end);
    } catch (Exception _) {
      return List.of();
    }
  }

  public static <T> List<T> sliceFromRange(Range range, List<T> list) {
    final var slicer = new ListSlicer(range);
    return slicer.slice(list);
  }

  public static <T> List<T> sliceFromRange(String range, List<T> list) {
    final var rangeObject = Range.fromRange(range);
    return sliceFromRange(rangeObject, list);
  }

}
