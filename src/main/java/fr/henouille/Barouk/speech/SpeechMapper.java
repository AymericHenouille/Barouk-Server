package fr.henouille.Barouk.speech;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import fr.henouille.Barouk.configuration.BaroukSpeechesConfiguration;
import fr.henouille.Barouk.configuration.RangeReader;
import fr.henouille.Barouk.speakers.SpeakerName;

@Service
@RequiredArgsConstructor
public class SpeechMapper {

  private final BaroukSpeechesConfiguration baroukSpeechesConfiguration;
  
  public Speech mapSpeech(List<Object> objects) {
    return new Speech.SpeechBuilder()
      .id(getId(objects))
      .title(getTitle(objects))
      .speakers(getSpeakers(objects))
      .build(); 
  }

  private String getId(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getId();
    final var result = new RangeReader(range).readRange(objects);
    final var id = result.getFirst();
    return id.toString();
  }

  private String getTitle(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getTitle();
    final var result = new RangeReader(range).readRange(objects);
    final var id = result.getFirst();
    return id.toString();
  }

  private List<String> getSpeakers(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getSpeakers();
    return new RangeReader(range)
      .readRange(objects)
      .stream()
      .map(Object::toString)
      .filter((entry) -> !entry.equals(""))
      .map(SpeakerName::fromString)
      .flatMap(List::stream)
      .map(SpeakerName::toNormalized)
      .collect(Collectors.toList()); 
  }
}
