package org.gedcomx.servlets;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author Ryan Heaton
 */
public class RedirectServlet extends HttpServlet {

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String location = getInitParameter("location");
    if (location == null) {
      resp.sendError(500);
    }
    resp.sendRedirect(location);
  }
}
