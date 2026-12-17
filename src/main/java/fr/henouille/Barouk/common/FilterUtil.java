package fr.henouille.barouk.common;

import java.util.Optional;
import java.util.function.Predicate;

public class FilterUtil {
  public static <T> Predicate<? super T> skipFilter(Optional<?> optional, Predicate<T> predicate) {
    return optional.isPresent()
      ? predicate
      : _ -> true;
  }

  public static boolean contain(String target, String contain) {
    final var targetLower = target.trim().toLowerCase();
    final var containLower = contain.trim().toLowerCase();
    return targetLower.contains(containLower) || containLower.contains(targetLower);
  }
}
