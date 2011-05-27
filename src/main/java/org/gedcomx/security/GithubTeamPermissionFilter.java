package org.gedcomx.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.common.json.JSONArray;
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
import java.util.Map;

/**
 * Filter that bases the permissions for a user on a specific github team.
 *
 * This filter doesn't work right now because github doesn't let oauth access tokens access team information.
 *
 * @author Ryan Heaton
 */
public class GithubTeamPermissionFilter extends GenericFilterBean {

  private static final String PERMISSIONS_ATTRIBUTE = GithubTeamPermissionFilter.class.getName() + "#PERMISSIONS_ATTRIBUTE";
  private int teamId = 58122; //github team id.
  private String teamsUri = "https://github.com/api/v2/json/organizations/FamilySearch/teams";
  private RestTemplate restTemplate = new RestTemplate();
  private OAuth2ProtectedResourceDetails resource;

  @Override
  protected void initFilterBean() throws ServletException {
    super.initFilterBean();

    Assert.notNull(this.resource);
  }

  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) servletRequest;
    String[] permissions = (String[]) request.getSession(true).getAttribute(PERMISSIONS_ATTRIBUTE);
    if (permissions == null) {
      permissions = readPermissions();
      request.getSession(true).setAttribute(PERMISSIONS_ATTRIBUTE, permissions);
    }

    if (permissions == null || permissions.length == 0) {
      throw new AccessDeniedException("User does not have admin, push, nor pull permission from 'GEDCOM Collaborators' team");
    }

    filterChain.doFilter(servletRequest, servletResponse);
  }

  private String[] readPermissions() throws ServletException {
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
      ResponseEntity<String> response = this.restTemplate.getForEntity(this.teamsUri + "?access_token=" + accessToken.getValue(), String.class);
      JSONObject object = new JSONObject(new JSONTokener(new StringReader(response.getBody())));
      JSONArray teams = object.getJSONArray("teams");
      for (int i = 0; i < teams.length(); i++) {
        JSONObject team = teams.getJSONObject(i);
        if (this.teamId == team.getInt("id")) {
          return new String[] {team.getString("permission")};
        }
      }

      return null;
    }
    catch (Exception e) {
      throw new ServletException(e);
    }
  }

  public int getTeamId() {
    return teamId;
  }

  public void setTeamId(int teamId) {
    this.teamId = teamId;
  }

  public String getTeamsUri() {
    return teamsUri;
  }

  public void setTeamsUri(String teamsUri) {
    this.teamsUri = teamsUri;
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
}
