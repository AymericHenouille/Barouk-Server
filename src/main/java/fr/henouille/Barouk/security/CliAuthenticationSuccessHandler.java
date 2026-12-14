package fr.henouille.barouk.security;

import java.io.IOException;
import java.time.Instant;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class CliAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

  private final AuthorizationCodeService authorizationCodeService;
  private final AuthenticationSuccessHandler fallback = new SavedRequestAwareAuthenticationSuccessHandler();

  @Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
    final var session = request.getSession(false);
    final var loginRequest = session == null ? null : (CliLoginRequest) session.getAttribute(CliAuthController.CLI_LOGIN_REQUEST);
    if (loginRequest == null) {
      fallback.onAuthenticationSuccess(request, response, authentication);
      return;
    }

    session.removeAttribute(CliAuthController.CLI_LOGIN_REQUEST);

    if (!loginRequest.getExpiresAt().isAfter(Instant.now())) {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "CLI Login request expired");
      return;
    }

    final var code = authorizationCodeService.generateCode(authentication.getName(), loginRequest.getCodeChallenge());
    final var redirectUri = UriComponentsBuilder.fromUriString("http://127.0.0.1")
      .port(loginRequest.getPort())
      .path("/callback")
      .queryParam("code", code)
      .queryParam("state", loginRequest.getState())
      .build()
      .encode()
      .toUriString();

    response.setHeader("Cache-Contorl", "no-store");
    response.setHeader("Referrer-Policy", "no-referrer");
    response.sendRedirect(redirectUri); 
	}

}
