package org.gedcomx.security;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author Ryan Heaton
 */
public class ApplicationFormFilter implements Filter {

  private String filterUrl = "/application";
  private String formUI = "/application.jsp";

  public void init(FilterConfig filterConfig) throws ServletException {
  }

  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) servletRequest;
    HttpServletResponse response = (HttpServletResponse) servletResponse;
    if (request.getRequestURI().endsWith(request.getContextPath() + filterUrl)) {
      if (request.getMethod().equalsIgnoreCase("post")) {
        response.sendError(404);
//        uncomment below to finish form processing logic.
//        boolean nda = request.getParameter("accept") != null;
//        String name = request.getParameter("name");
//        String email = request.getParameter("email");
//        String githubUsername = request.getParameter("githubUsername");
//        if (!nda) {
//          sendError(request, response, "You need to acknowledge the NDA.");
//        }
//        else {
//        }
      }
      else {
        request.getRequestDispatcher(this.formUI).forward(request, servletResponse);
      }
    }
    else {
      filterChain.doFilter(servletRequest, servletResponse);
    }
  }

  private void sendError(HttpServletRequest request, HttpServletResponse response, String message) throws IOException, ServletException {
    request.setAttribute("errorMessage", message);
    request.getRequestDispatcher(this.formUI).forward(request, response);
  }

  public void destroy() {
  }

  public void setFilterUrl(String filterUrl) {
    this.filterUrl = filterUrl;
  }

  public void setFormUI(String formUI) {
    this.formUI = formUI;
  }
}
