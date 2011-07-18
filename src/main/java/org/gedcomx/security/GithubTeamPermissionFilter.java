package org.gedcomx.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.common.json.JSONArray;
import org.springframework.security.oauth2.common.json.JSONObject;
import org.springframework.security.oauth2.common.json.JSONTokener;
import org.springframework.security.oauth2.consumer.OAuth2AccessTokenRequiredException;
import org.springframework.security.oauth2.consumer.OAuth2SecurityContext;
import org.springframework.security.oauth2.consumer.OAuth2SecurityContextHolder;

import javax.servlet.ServletException;
import java.io.StringReader;
import java.util.Map;

/**
 * Filter that bases the permissions for a user on a specific github team.
 *
 * This filter doesn't work right now because github doesn't let oauth access tokens access team information.
 *
 * @author Ryan Heaton
 */
public class GithubTeamPermissionFilter extends GithubPermissionFilter {

  private String teamsUri = "https://api.github.com/teams/58122/members";

  @Override
  protected Boolean isMember(String loginName) throws ServletException {
    OAuth2SecurityContext context = OAuth2SecurityContextHolder.getContext();
    if (context == null) {
      throw new IllegalStateException("No OAuth 2 security context has been established. Unable to access resource '" + this.resource.getId() + "'.");
    }

    Map<String, OAuth2AccessToken> accessTokens = context.getAccessTokens();
    OAuth2AccessToken accessToken = accessTokens == null ? null : accessTokens.get(this.resource.getId());
    if (accessToken == null) {
      throw new OAuth2AccessTokenRequiredException("No OAuth 2 security context has been established. Unable to access resource '" + this.resource.getId() + "'.", this.resource);
    }

    try {
      ResponseEntity<String> response = this.restTemplate.getForEntity(this.teamsUri + "?access_token=" + accessToken.getValue(), String.class);
      JSONArray teams = new JSONArray(new JSONTokener(new StringReader(response.getBody())));
      for (int i = 0; i < teams.length(); i++) {
        JSONObject team = teams.getJSONObject(i);
        if (loginName.equals(team.getString("login"))) {
          return true;
        }
      }

      return false;
    }
    catch (Exception e) {
      throw new ServletException(e);
    }
  }

  public void setTeamsUri(String teamsUri) {
    this.teamsUri = teamsUri;
  }

}
