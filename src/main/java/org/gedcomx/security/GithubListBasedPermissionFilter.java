package org.gedcomx.security;

import javax.servlet.ServletException;
import java.util.ArrayList;
import java.util.List;

/**
 * Filter that allows specific github users to access the site.
 *
 * @author Ryan Heaton
 */
public class GithubListBasedPermissionFilter extends GithubPermissionFilter {

  private List<String> authorizedGithubUsers = new ArrayList<String>();

  @Override
  protected Boolean isMember(String loginName) throws ServletException {
    return this.authorizedGithubUsers.contains(loginName);
  }

  public void setAuthorizedGithubUsers(List<String> authorizedGithubUsers) {
    this.authorizedGithubUsers = authorizedGithubUsers;
  }
}
