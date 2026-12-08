package fr.henouille.barouk.speakers;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

import fr.henouille.barouk.common.SheetsFactory;
import fr.henouille.barouk.configuration.BaroukSpeakersConfiguration;

@Component 
@RequiredArgsConstructor 
public class SpeakerSheetsFactory {
  
  private final BaroukSpeakersConfiguration baroukSpeakersConfiguration;

  public SpeakerSheets createFromValues(Integer id, List<Object> objects) {
    return new SpeakerSheets.SpeakerSheetsBuilder()
      .id(id.toString())
      .fullName(createFullName(objects))
      .congregation(createCongregation(objects))
      .phone(createPhone(objects))
      .cellPhone(createCellPhone(objects))
      .email(createEmail(objects))
      .jwEmail(createJwEmail(objects))
      .comment(createComment(objects))
      .build();
  }

  private String createFullName(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getFullName();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createCongregation(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getCongregation();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createPhone(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getPhone();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createCellPhone(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getCellPhone();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createEmail(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getEmail();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createJwEmail(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getJwEmail();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

  private String createComment(List<Object> objects) {
    final var range = baroukSpeakersConfiguration.getComment();
    return SheetsFactory.findFirstFromRange(range, objects);
  }

}
