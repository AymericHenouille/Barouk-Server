package fr.henouille.barouk.speech;

import java.util.List;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

import fr.henouille.barouk.common.ListSlicer;
import fr.henouille.barouk.common.SheetsFactory;
import fr.henouille.barouk.configuration.BaroukSpeechesConfiguration;
import fr.henouille.barouk.speakers.SpeakerName;

@Component
@RequiredArgsConstructor 
public class SpeechSheetsFactory {

  private final BaroukSpeechesConfiguration baroukSpeechesConfiguration;

  public SpeechSheets createSpeechSheets(List<Object> objects) {
    return new SpeechSheets.SpeechSheetsBuilder()
      .id(createId(objects))
      .title(createTitle(objects))
      .speakers(createSpeakers(objects))
      .build();
  }

  private String createId(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getId();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createTitle(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getTitle();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private List<String> createSpeakers(List<Object> objects) {
    final var range = baroukSpeechesConfiguration.getSpeakers();
    return ListSlicer.sliceFromRange(range, objects).stream()
      .map(Object::toString)
      .map(SpeakerName::fromString)
      .flatMap(List::stream)
      .map(SpeakerName::toNormalized)
      .collect(Collectors.toList());
  }

}
