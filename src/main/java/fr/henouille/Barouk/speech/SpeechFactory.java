package fr.henouille.barouk.speech;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Component;

import fr.henouille.barouk.speakers.Speaker;

@Component 
public class SpeechFactory {

  public Speech createFromSpeechSheets(SpeechSheets speech, Stream<Speaker> speakers) {
    return Speech.builder()
      .id(createIdFromSpeechSheets(speech))
      .title(createTitleFromSpeechSheets(speech))
      .speakers(createSpeakersFromSpeechSheets(speech, speakers))
      .build();
  }

  public String createIdFromSpeechSheets(SpeechSheets speech) {
    return speech.getId();
  }

  public String createTitleFromSpeechSheets(SpeechSheets speech) {
    return speech.getTitle();
  }

  public List<Speaker> createSpeakersFromSpeechSheets(SpeechSheets speech, Stream<Speaker> speakers) {
    final var speakersName = speech.getSpeakers();
    return speakers.filter((speaker) -> {
      final var fullName = speaker.getFullName();
      return speakersName.stream().anyMatch((name) -> {
        return name.equals(fullName);
      });
    }).collect(Collectors.toList());
  }

}
