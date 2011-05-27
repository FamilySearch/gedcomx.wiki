package org.gedcomx.security;

import org.springframework.security.oauth2.common.DefaultOAuth2SerializationService;
import org.springframework.security.oauth2.common.OAuth2AccessToken;

import java.util.Map;

/**
 * @author Ryan Heaton
 */
public class GithubOAuth2SerializationService extends DefaultOAuth2SerializationService {

  @Override
  public OAuth2AccessToken deserializeAccessToken(Map<String, String> tokenParams) {
    OAuth2AccessToken accessToken = super.deserializeAccessToken(tokenParams);
    if ("bearer".equals(accessToken.getTokenType())) {
      //support an older oauth version for github.
      accessToken.setTokenType("OAuth2");
    }
    return accessToken;
  }
}
