package fr.henouille.barouk.speakers;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class SpeakerService {

  private final SpeakerSheetsRepository speakerSheetsRepository;
  private final SpeakerFactory speakerFactory;

  public List<Speaker> findAllSpeakers(String accessToken) throws GeneralSecurityException, IOException {
    return speakerSheetsRepository.findAll(accessToken).stream()
      .map(speakerFactory::createFromSpeakerSheets)
      .collect(Collectors.toList());
  }

  public Optional<Speaker> findSpeakerById(String accessToken, String id) throws GeneralSecurityException, IOException {
    return speakerSheetsRepository.findById(accessToken, id)
      .map(speakerFactory::createFromSpeakerSheets);
  }

}
