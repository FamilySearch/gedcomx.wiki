package org.gedcomx.security;

import org.springframework.security.web.RedirectStrategy;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Strategy for splashing the user on the explanation page before redirecting to Github.
 *
 * @author Ryan Heaton
 */
public class ExplanationPageRedirectStrategy implements RedirectStrategy {

  public void sendRedirect(HttpServletRequest request, HttpServletResponse response, String url) throws IOException {
    try {
      request.getSession(true).setAttribute(GithubPermissionFilter.SAVED_REQUEST_ATTRIBUTE, request.getRequestURI());
      request.setAttribute("github-redirect-url", response.encodeRedirectURL(url));
      request.getRequestDispatcher("/github_splash.jsp").forward(request, response);
    }
    catch (ServletException e) {
      throw new RuntimeException(e);
    }
  }
}
