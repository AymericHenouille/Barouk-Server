package fr.henouille.barouk.common;

import java.util.List;

import lombok.Data;

@Data 
public class ListSlicer {
  
  private final Range range;

  public <T> List<T> slice(List<T> list) {
    final var start = normalize(range.getStart().orElse(0), list); 
    final var end = normalize(range.getEnd().orElse(list.size() - 1) + 1, list);
    return list.subList(start, end);
  }

  private <T> Integer normalize(Integer value, List<T> list) {
    return Math.min(Math.max(0, value), list.size());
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
