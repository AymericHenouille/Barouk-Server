package fr.henouille.barouk.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RangeTests {
  
  @Test 
  void shouldCreateRangeWithOneValue() {
    final var range = Range.fromRange("42");
    final var start = range.getStart().get();
    final var end = range.getEnd().get();

    assertEquals(42, start);
    assertEquals(42, end);
  }

  @Test 
  void shouldCreateRangeWithTwoValue() {
    final var range = Range.fromRange("21-75");
    final var start = range.getStart().get();
    final var end = range.getEnd().get();

    assertEquals(21, start);
    assertEquals(75, end);
  }

  @Test 
  void shouldCreateRangeWithOnlyStartValue() {
    final var range = Range.fromRange("15-");
    final var start = range.getStart().get();
    final var end = range.getEnd().isEmpty();

    assertEquals(15, start);
    assertEquals(true, end);
  }

  @Test 
  void shouldCreateRangeWithOnlyEndValue() {
    final var range = Range.fromRange("-67");
    final var start = range.getStart().isEmpty();
    final var end = range.getEnd().get();

    assertEquals(true, start);
    assertEquals(67, end);
  }

  @Test 
  void shouldCreateRangeWithNoValue() {
    final var range = Range.fromRange("-");
    final var start = range.getStart().isEmpty();
    final var end = range.getEnd().isEmpty();

    assertEquals(true, start);
    assertEquals(true, end);
  }

  @Test 
  void shouldCreateRangeWithNaNValue() {
    final var range = Range.fromRange("wicket");
    final var start = range.getStart().isEmpty();
    final var end = range.getEnd().isEmpty();

    assertEquals(true, start);
    assertEquals(true, end);
  }

  @Test 
  void shouldCreateRangeWithStartNaNValue() {
    final var range = Range.fromRange("wicket-7");
    final var start = range.getStart().isEmpty();
    final var end = range.getEnd().get();

    assertEquals(true, start);
    assertEquals(7, end);
  }

  @Test 
  void shouldCreateRangeWithEndNaNValue() {
    final var range = Range.fromRange("2-wicket");
    final var start = range.getStart().get();
    final var end = range.getEnd().isEmpty();

    assertEquals(2, start);
    assertEquals(true, end);
  }

}
