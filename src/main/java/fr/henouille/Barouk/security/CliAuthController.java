package fr.henouille.barouk.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
public class CliAuthController {
  public static final String CLI_LOGIN_REQUEST = "CLI_LOGIN_REQUEST";

  @GetMapping("/auth/cli/start")
  public String start(
    @RequestParam("code_challenge")
    String codeChallenge,
    @RequestParam
    Integer port,
    @RequestParam
    String state,
    HttpServletRequest request
  ) {
    if (!codeChallenge.matches(AuthorizationCodeService.CODE_CHALLENGE_PATTERN)
        || state.matches(AuthorizationCodeService.CODE_CHALLENGE_PATTERN)
        || port < 1024
        || port > 65535)
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invlid CLI login request");

    final var now = Instant.now();
    final var loginRequest = CliLoginRequest.builder()
      .codeChallenge(codeChallenge)
      .port(port)
      .state(state)
      .expiresAt(now.plusSeconds(300))
      .build();
    request.getSession().setAttribute(CLI_LOGIN_REQUEST, loginRequest);
    return "redirect:/oauth2/authorization/google";
  }
}
