package fr.henouille.barouk.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class ListSlicerTests {
  
  @Test 
  void shouldSliceAListFromString() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(3, 4, 5);
    final var result = ListSlicer.sliceFromRange("3-5", list);

    assertEquals(expected, result);
  }
  
  @Test 
  void shouldSliceAListFromRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(3, 4, 5);
    final var start = Optional.ofNullable(3);
    final var end = Optional.ofNullable(5);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListFromFullRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var start = Optional.ofNullable(0);
    final var end = Optional.ofNullable(11);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListFromNegativeStart() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(0, 1, 2, 3, 4, 5);
    final var start = Optional.ofNullable(-5);
    final var end = Optional.ofNullable(5);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListFromBiggerEnd() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(5, 6, 7, 8, 9, 10);
    final var start = Optional.ofNullable(5);
    final var end = Optional.ofNullable(100);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithNoEnd() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(5, 6, 7, 8, 9, 10);
    final Optional<Integer> start = Optional.ofNullable(5);
    final Optional<Integer> end = Optional.ofNullable(null);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithNoStart() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(0, 1, 2, 3, 4, 5);
    final Optional<Integer> start = Optional.ofNullable(null);
    final Optional<Integer> end = Optional.ofNullable(5);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithNoStartAndNoEnd() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final Optional<Integer> start = Optional.ofNullable(null);
    final Optional<Integer> end = Optional.ofNullable(null);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithOneValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of(5);
    final Optional<Integer> start = Optional.ofNullable(5);
    final Optional<Integer> end = Optional.ofNullable(5);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithOneBigValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of();
    final Optional<Integer> start = Optional.ofNullable(100);
    final Optional<Integer> end = Optional.ofNullable(100);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

  @Test 
  void shouldSliceAListWithOneSmallValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var expected = List.of();
    final Optional<Integer> start = Optional.ofNullable(-1);
    final Optional<Integer> end = Optional.ofNullable(-1);
    final var range = new Range(start, end);
    final var result = ListSlicer.sliceFromRange(range, list);

    assertEquals(expected, result);
  }

}
