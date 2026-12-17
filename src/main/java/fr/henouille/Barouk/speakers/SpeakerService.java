package fr.henouille.barouk.speakers;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import fr.henouille.barouk.common.FilterUtil;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class SpeakerService {

  private final SpeakerSheetsRepository speakerSheetsRepository;
  private final SpeakerFactory speakerFactory;

  public Stream<Speaker> findAllSpeakers(String accessToken) throws GeneralSecurityException, IOException {
    return speakerSheetsRepository.findAll(accessToken)
      .map(speakerFactory::createFromSpeakerSheets);
  }

  public Optional<Speaker> findSpeakerById(String accessToken, String id) throws GeneralSecurityException, IOException {
    return speakerSheetsRepository.findById(accessToken, id)
      .map(speakerFactory::createFromSpeakerSheets);
  }

  public List<Speaker> findSpeakersByFilter(String accessToken, SpeakerFilter filter) throws GeneralSecurityException, IOException {
    return findAllSpeakers(accessToken)
      .filter(applySearchFilter(filter))
      .filter(applyCongregationFilter(filter))
      .collect(Collectors.toList());
  }

  private Predicate<? super Speaker> applySearchFilter(SpeakerFilter filter) {
    return FilterUtil.<Speaker>skipFilter(filter.getCongregation(), speaker -> {
      final var search = filter.getSearch().orElse("");
      final var containFirstName = FilterUtil.contain(speaker.getFirstName(), search);
      final var containLastName = FilterUtil.contain(speaker.getLastName(), search);
      return containFirstName || containLastName;
    });
  }

  private Predicate<? super Speaker> applyCongregationFilter(SpeakerFilter filter) {
    return FilterUtil.<Speaker>skipFilter(filter.getCongregation(), speaker -> {
      final var congregation = filter.getCongregation().orElse("");
      return FilterUtil.contain(speaker.getCongregation(), congregation);
    });
  }

}
