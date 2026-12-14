package fr.henouille.barouk.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.time.Instant;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth/cli")
@RequiredArgsConstructor 
public class CliAuthController {
  public static final String CLI_LOGIN_REQUEST = "CLI_LOGIN_REQUEST";

  private final AuthorizationCodeService authorizationCodeService;
  private final JwtService jwtService;

  @GetMapping("/start")
  public ResponseEntity<Void> start(
    @RequestParam("code_challenge") String codeChallenge,
    @RequestParam Integer port,
    @RequestParam String state,
    HttpServletRequest request
  ) {
    if (!codeChallenge.matches(AuthorizationCodeService.CODE_CHALLENGE_PATTERN)
      || !state.matches(AuthorizationCodeService.CODE_CHALLENGE_PATTERN)
      || port < 1024
      || port > 65535)
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid CLI login request");

    final var now = Instant.now();
    final var loginRequest = CliLoginRequest.builder()
      .codeChallenge(codeChallenge)
      .port(port)
      .state(state)
      .expiresAt(now.plusSeconds(300))
      .build();
    request.getSession().setAttribute(CLI_LOGIN_REQUEST, loginRequest);
    return ResponseEntity
      .status(HttpStatus.FOUND)
      .location(URI.create("/oauth2/authorization/google"))
      .build();
  }

  @PostMapping("/token")
  @ResponseBody 
  public ResponseEntity<TokenResponse> token(@RequestParam String code, @RequestParam("code_verifier") String codeVerifier) {
    try {
      final var principalName = authorizationCodeService.consumeCode(code, codeVerifier);
      final var token = jwtService.generateToken(principalName);
      final var response = TokenResponse.builder().accessToken(token).build();
      return ResponseEntity.ok()
        .cacheControl(CacheControl.noStore())
        .header("Pragma", "no-cache")
        .body(response);
    } catch (IllegalArgumentException exception) {
        exception.printStackTrace();
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid_grant");
    }
  }

}
