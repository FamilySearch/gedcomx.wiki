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
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Filter that allows specific github users to access the site.
 *
 * @author Ryan Heaton
 */
public class GithubListBasedPermissionFilter extends GenericFilterBean {

  private static final String GITHUB_LOGIN_ID_ATTRIBUTE = GithubListBasedPermissionFilter.class.getName() + "#GITHUB_LOGIN_ID_ATTRIBUTE";
  private String profileUri = "https://github.com/api/v2/json/user/show";
  private RestTemplate restTemplate = new RestTemplate();
  private OAuth2ProtectedResourceDetails resource;
  private List<String> authorizedGithubUsers = new ArrayList<String>();

  @Override
  protected void initFilterBean() throws ServletException {
    super.initFilterBean();

    Assert.notNull(this.resource);
  }

  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) servletRequest;
    String githubLogin = (String) request.getSession(true).getAttribute(GITHUB_LOGIN_ID_ATTRIBUTE);
    if (githubLogin == null) {
      githubLogin = readGithubLoginId();
      request.getSession(true).setAttribute(GITHUB_LOGIN_ID_ATTRIBUTE, githubLogin);
    }

    if (!this.authorizedGithubUsers.contains(githubLogin)) {
      throw new AccessDeniedException("User '" + githubLogin + "'does not permission to access the site.");
    }

    filterChain.doFilter(servletRequest, servletResponse);
  }

  private String readGithubLoginId() throws ServletException {
    OAuth2SecurityContext context = OAuth2SecurityContextHolder.getContext();
    if (context == null) {
      throw new IllegalStateException("No OAuth 2 security context has been established. Unable to access resource '" + this.resource.getId() + "'.");
    }

    Map<String,OAuth2AccessToken> accessTokens = context.getAccessTokens();
    OAuth2AccessToken accessToken = accessTokens == null ? null : accessTokens.get(this.resource.getId());
    if (accessToken == null) {
      throw new OAuth2AccessTokenRequiredException("No OAuth 2 security context has been established. Unable to access resource '" + this.resource.getId() + "'.", this.resource);
    }

    try {
      ResponseEntity<String> response = this.restTemplate.getForEntity(this.profileUri + "?access_token=" + accessToken.getValue(), String.class);
      JSONObject envelope = new JSONObject(new JSONTokener(new StringReader(response.getBody())));
      JSONObject user = envelope.getJSONObject("user");
      return user.getString("login");
    }
    catch (Exception e) {
      throw new ServletException(e);
    }
  }

  public String getProfileUri() {
    return profileUri;
  }

  public void setProfileUri(String profileUri) {
    this.profileUri = profileUri;
  }

  public RestTemplate getRestTemplate() {
    return restTemplate;
  }

  public void setRestTemplate(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public OAuth2ProtectedResourceDetails getResource() {
    return resource;
  }

  public void setResource(OAuth2ProtectedResourceDetails resource) {
    this.resource = resource;
  }

  public List<String> getAuthorizedGithubUsers() {
    return authorizedGithubUsers;
  }

  public void setAuthorizedGithubUsers(List<String> authorizedGithubUsers) {
    this.authorizedGithubUsers = authorizedGithubUsers;
  }
}
