package fr.henouille.barouk.speakers;

import org.springframework.stereotype.Component;

@Component 
public class SpeakerFactory {

  public Speaker createFromSpeakerSheets(SpeakerSheets speaker) {
    return new Speaker.SpeakerBuilder()
      .id(createIdFromSpeakerSheets(speaker))
      .firstName(createFirstNameFromSpeakerSheets(speaker))
      .lastName(createLastNameFromSpeakerSheets(speaker))
      .fullName(createFullNameFromSpeakerSheets(speaker))
      .congregation(createCongregationFromSpeakerSheets(speaker))
      .phone(createPhoneFromSpeakerSheets(speaker))
      .cellPhone(createCellPhoneFromSpeakerSheets(speaker))
      .email(createEmailFromSpeakerSheets(speaker))
      .jwEmail(createJwEmailFromSpeakerSheets(speaker))
      .comment(createCommentFromSpeakerSheets(speaker))
      .build();
  }

  private String createIdFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getId();
  }

  private String createFirstNameFromSpeakerSheets(SpeakerSheets speaker) {
    final var fullName = speaker.getFullName();
    final var speakerName = new SpeakerName(fullName);
    return speakerName.getFirstName();
  }

  private String createLastNameFromSpeakerSheets(SpeakerSheets speaker) {
    final var fullName = speaker.getFullName();
    final var speakerName = new SpeakerName(fullName);
    return speakerName.getLastName();
  }

  private String createFullNameFromSpeakerSheets(SpeakerSheets speaker) {
    final var fullName = speaker.getFullName();
    final var speakerName = new SpeakerName(fullName);
    return speakerName.toNormalized();
  }

  private String createCongregationFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getCongregation();
  }

  private String createPhoneFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getPhone();
  }

  private String createCellPhoneFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getCellPhone();
  }

  private String createEmailFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getEmail();
  }

  private String createJwEmailFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getJwEmail();
  }

  private String createCommentFromSpeakerSheets(SpeakerSheets speaker) {
    return speaker.getComment();
  }

}
