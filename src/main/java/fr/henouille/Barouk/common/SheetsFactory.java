package fr.henouille.barouk.common;

import java.util.List;

public class SheetsFactory {

  public static <T> String findFirst(List<T> list, String defaultValue) {
    return list.stream().findFirst().map(Object::toString).orElse(defaultValue);
  }
  
  public static <T> String findFirstFromRange(String range, List<T> list, String defaultValue) {
    final var parts = ListSlicer.sliceFromRange(range, list);
    return findFirst(parts, defaultValue);
  }


  public static <T> String findFirstFromRange(Range range, List<T> list, String defaultValue) {
    final var parts = ListSlicer.sliceFromRange(range, list);
    return findFirst(parts, defaultValue);
  }


  public static <T> String findFirstFromRange(String range, List<T> list) {
    return findFirstFromRange(range, list, "");
  }


  public static <T> String findFirstFromRange(Range range, List<T> list) {
    return findFirstFromRange(range, list, "");
  }

}
