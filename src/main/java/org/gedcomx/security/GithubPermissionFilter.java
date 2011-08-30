package org.gedcomx.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.common.json.JSONObject;
import org.springframework.security.oauth2.common.json.JSONTokener;
import org.springframework.security.oauth2.consumer.OAuth2AccessTokenRequiredException;
import org.springframework.security.oauth2.consumer.OAuth2ProtectedResourceDetails;
import org.springframework.security.oauth2.consumer.OAuth2SecurityContext;
import org.springframework.security.oauth2.consumer.OAuth2SecurityContextHolder;
import org.springframework.util.Assert;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.GenericFilterBean;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.StringReader;
import java.util.Map;

/**
 * @author Ryan Heaton
 */
public abstract class GithubPermissionFilter extends GenericFilterBean {

  protected static final String OK_ATTRIBUTE = GithubTeamPermissionFilter.class.getName() + "#OK_ATTRIBUTE";
  protected static final String LOGIN_NAME_ATTRIBUTE = GithubTeamPermissionFilter.class.getName() + "#LOGIN_NAME_ATTRIBUTE";
  protected static final String SAVED_REQUEST_ATTRIBUTE = GithubTeamPermissionFilter.class.getName() + "#SAVED_REQUEST_ATTRIBUTE";
  protected String userUri = "https://api.github.com/user";
  protected RestTemplate restTemplate = new RestTemplate();
  protected OAuth2ProtectedResourceDetails resource;

  @Override
  protected void initFilterBean() throws ServletException {
    super.initFilterBean();

    Assert.notNull(this.resource);
  }

  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) servletRequest;
    HttpSession session = request.getSession(true);
    String loginName = (String) session.getAttribute(LOGIN_NAME_ATTRIBUTE);
    if (loginName == null) {
      loginName = readLogin();
      if (loginName == null) {
        throw new IllegalStateException("Unable to load the github login name for the current user.");
      }
      session.setAttribute(LOGIN_NAME_ATTRIBUTE, loginName);
    }

    Boolean ok = (Boolean) session.getAttribute(OK_ATTRIBUTE);
    if (ok == null) {
      ok = isMember(loginName);
      session.setAttribute(OK_ATTRIBUTE, ok);
    }

    if (!ok) {
      throw new AccessDeniedException(String.format("User '%s' does not have admin, push, nor pull permission from 'GEDCOM Collaborators' team", loginName));
    }

    String lastRequest = (String) session.getAttribute(SAVED_REQUEST_ATTRIBUTE);
    session.removeAttribute(SAVED_REQUEST_ATTRIBUTE);
    if (lastRequest != null) {
      ((HttpServletResponse)servletResponse).sendRedirect(lastRequest);
    }
    else {
      filterChain.doFilter(servletRequest, servletResponse);
    }

  }

  private String readLogin() throws ServletException {
    OAuth2SecurityContext context = OAuth2SecurityContextHolder.getContext();
    if (context == null) {
      throw new IllegalStateException("No OAuth 2 security context has been established. Unable to access resource '" + this.resource.getId() + "'.");
    }

    Map<String,OAuth2AccessToken> accessTokens = context.getAccessTokens();
    OAuth2AccessToken accessToken = accessTokens == null ? null : accessTokens.get(this.resource.getId());
    if (accessToken == null) {
      throw new OAuth2AccessTokenRequiredException("No access token has been obtained for resource '" + this.resource.getId() + "'.", this.resource);
    }

    try {
      ResponseEntity<String> response = this.restTemplate.getForEntity(this.userUri + "?access_token=" + accessToken.getValue(), String.class);
      JSONObject user = new JSONObject(new JSONTokener(new StringReader(response.getBody())));
      return user.getString("login");
    }
    catch (Exception e) {
      throw new ServletException(e);
    }
  }

  protected abstract Boolean isMember(String loginName) throws ServletException;

  public void setUserUri(String userUri) {
    this.userUri = userUri;
  }

  public void setRestTemplate(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public void setResource(OAuth2ProtectedResourceDetails resource) {
    this.resource = resource;
  }
}
