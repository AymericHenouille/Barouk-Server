package fr.henouille.barouk.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class SheetsFactoryTests {

  @Test 
  void shouldFindFirstValue() {
    final var list = List.of(2, 3, 4, 5);
    final var element = SheetsFactory.findFirst(list, "wicket");  
    assertEquals("2", element);
  }

  @Test 
  void shouldReturnDefaultValue() {
    final var list = List.of();
    final var element = SheetsFactory.findFirst(list, "wicket");  
    assertEquals("wicket", element);
  }

  @Test 
  void shouldReturnFirstValueFromStringRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var element = SheetsFactory.findFirstFromRange("3-5", list, "wicket");  
    assertEquals("3", element);
  }


  @Test 
  void shouldReturnDefaultValueFromStringRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var element = SheetsFactory.findFirstFromRange("11", list, "wicket");  
    assertEquals("wicket", element);
  }

  @Test 
  void shouldReturnFirstValueFromRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var start = Optional.of(3);
    final var end = Optional.of(5);
    final var range = new Range(start, end);
    final var element = SheetsFactory.findFirstFromRange(range, list, "wicket");  
    assertEquals("3", element);
  }

  @Test 
  void shouldReturnDefaultValueFromRange() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var start = Optional.of(11);
    final var end = Optional.of(11);
    final var range = new Range(start, end);
    final var element = SheetsFactory.findFirstFromRange(range, list, "wicket");  
    assertEquals("wicket", element);
  }


  @Test 
  void shouldReturnFirstValueFromStringRangeWithDefaultDefaultValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var element = SheetsFactory.findFirstFromRange("3-5", list);  
    assertEquals("3", element);
  }


  @Test 
  void shouldReturnDefaultValueFromStringRangeWithDefaultDefaultValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var element = SheetsFactory.findFirstFromRange("11", list);  
    assertEquals("", element);
  }

  @Test 
  void shouldReturnFirstValueFromRangeWithDefaultDefaultValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var start = Optional.of(3);
    final var end = Optional.of(5);
    final var range = new Range(start, end);
    final var element = SheetsFactory.findFirstFromRange(range, list);  
    assertEquals("3", element);
  }


  @Test 
  void shouldReturnDefaultValueFromRangeWithDefaultDefaultValue() {
    final var list = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    final var start = Optional.of(11);
    final var end = Optional.of(11);
    final var range = new Range(start, end);
    final var element = SheetsFactory.findFirstFromRange(range, list);  
    assertEquals("", element);
  }

}
