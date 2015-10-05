package org.gedcomx.servlets;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;

/**
 * @author Ryan Heaton
 */
public class SchemaFilter implements Filter {

  private Properties typeLocations = new Properties();
  private ServletContext servletContext;

  public void init(FilterConfig filterConfig) throws ServletException {
    this.servletContext = filterConfig.getServletContext();
    InputStream typeLocations = this.servletContext.getResourceAsStream("/WEB-INF/type-locations.properties");
    if (typeLocations != null) {
      try {
        this.typeLocations.load(typeLocations);
      }
      catch (IOException e) {
        throw new ServletException(e);
      }
    }
  }

  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest req = (HttpServletRequest) request;
    String requestURI = req.getRequestURI();
    String path = requestURI.substring(req.getContextPath().length());
    if (!path.endsWith(".html")) {
      URL resource = servletContext.getResource(path + ".html");
      if (resource != null) {
        req.getRequestDispatcher(path + ".html").forward(request, response);
        return;
      }

      if (path.startsWith("/")) {
        path = path.substring(1);
      }

      if (this.typeLocations.containsKey(path)) {
        ((HttpServletResponse)response).sendRedirect(req.getContextPath() + this.typeLocations.getProperty(path));
        return;
      }
    }

    chain.doFilter(request, response);

  }

  public void destroy() {

  }

}
