package fr.henouille.barouk.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service 
public class AuthorizationCodeService {
  public static final String CODE_CHALLENGE_PATTERN = "[a-zA-Z0-9_-]{43}";
  public static final String VERIFIER_PATTERN = "[A-Za-z0-9._~-]{43,128}";

  private final SecureRandom random = new SecureRandom();
  private final Map<String, AuthorizationCode> codes = new ConcurrentHashMap<>();

  public String generateCode(String principalName, String codeChallenge) {
    if (codeChallenge == null || !codeChallenge.matches(AuthorizationCodeService.CODE_CHALLENGE_PATTERN))
      throw new IllegalArgumentException("Invalid code challenge");
    final var bytes = new byte[32];
    final var now = Instant.now();

    codes.entrySet().removeIf(entry -> !entry.getValue().getExpiredAt().isAfter(now));
    random.nextBytes(bytes);
    
    final var code = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    final var authorizationCode = AuthorizationCode.builder()
      .principalName(principalName)
      .codeChallenge(codeChallenge)
      .expiredAt(now.plusSeconds(60))
      .build();
    
    codes.put(code, authorizationCode);

    return code;
  }

  public String generateChallenge(String verifier) {
    try {
      final var bytes = verifier.getBytes(StandardCharsets.US_ASCII);
      final var digest = MessageDigest.getInstance("SHA-256");
      final var hash = digest.digest(bytes);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
    } catch (NoSuchAlgorithmException exception) {
      throw new IllegalStateException(exception);
    }
  }

  public String consumeCode(String code, String verifier) {
    if (code == null || verifier == null || !verifier.matches(AuthorizationCodeService.VERIFIER_PATTERN))
      throw new IllegalArgumentException("Invalid grant");
    
    final var authorization = codes.get(code);
    final var now = Instant.now();
    
    if (authorization == null || !authorization.getExpiredAt().isAfter(now))
      throw new IllegalArgumentException("Token expired");


    final var challenge = generateChallenge(verifier);
    final var codeChallengeBytes = authorization.getCodeChallenge().getBytes(StandardCharsets.US_ASCII);
    final var challegeBytes = challenge.getBytes(StandardCharsets.US_ASCII);
    if (!MessageDigest.isEqual(codeChallengeBytes, challegeBytes))
      throw new IllegalArgumentException("Invalid grant");

    if (!codes.remove(code, authorization))
      throw new IllegalArgumentException("Invalid grant");

    return authorization.getPrincipalName();
  }
}
