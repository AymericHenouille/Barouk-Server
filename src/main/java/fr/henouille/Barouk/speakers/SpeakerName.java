package fr.henouille.Barouk.speakers;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SpeakerName {

  private static final String LAST_NAME = "[\\p{Lu}][\\p{Lu}\\p{M}'’\\-]*";
  private static final String FIRST_NAME = String.format("(?!%s(?!\\S))[\\p{L}\\p{M}'’\\-]+", LAST_NAME);
  private static final String COMPOUND_LAST_NAME = String.format("%s(?:\\s+%s)*", LAST_NAME, LAST_NAME);

  private static final Pattern CAPITALIZE_PATTERN = Pattern.compile("(^|[\\s\\-’'])(\\p{L})");
  private static final Pattern LAST_NAME_PATTERN = Pattern.compile(LAST_NAME);
  private static final Pattern FULL_NAME_PATTERN = Pattern.compile(String.format(
    "(?<!\\S)(?:%s\\s+%s|%s\\s+%s)(?!\\S)",
    COMPOUND_LAST_NAME,
    FIRST_NAME,
    FIRST_NAME,
    COMPOUND_LAST_NAME
  ));

  private String fullName;

  private String getNonNullFullName() {
    return this.fullName == null
      ? ""
      : this.fullName.strip();
  }

  private Stream<String> words() {
    return Arrays.stream(getNonNullFullName().split("\\s+"))
      .filter(word -> !word.isBlank());
  }

  private static boolean isLastName(String word) {
    return LAST_NAME_PATTERN.matcher(word).matches();
  }

  public String getFirstName() {
    return words()
      .filter(word -> !isLastName(word))
      .collect(Collectors.joining(" "));
  }

  public String getLastName() {
    return words()
      .filter(SpeakerName::isLastName)
      .collect(Collectors.joining(" "));
  }

  public String toNormalized() {
    final var firstName = capitalize(getFirstName());
    final var lastName = capitalize(getLastName());
    return String.format("%s %s", firstName, lastName).strip();
  }

  private static String capitalize(String value) {
    if (value == null || value.isBlank()) {
      return "";
    }

    return CAPITALIZE_PATTERN
      .matcher(value.strip().toLowerCase(Locale.ROOT))
      .replaceAll(match ->
        match.group(1) + match.group(2).toUpperCase(Locale.ROOT)
      );
  }

  private static String normalize(String value) {
    return value
      .replaceAll("(?<=\\p{Lu})\\R(?=\\p{Lu}+(?!\\S))", "")
      .replaceAll("\\s+", " ")
      .strip();
  }

  public static List<SpeakerName> fromString(String names) {
    if (names == null || names.isBlank()) {
      return List.of();
    }

    return FULL_NAME_PATTERN
      .matcher(normalize(names))
      .results()
      .map(MatchResult::group)
      .map(SpeakerName::new)
      .toList();
  }
}
