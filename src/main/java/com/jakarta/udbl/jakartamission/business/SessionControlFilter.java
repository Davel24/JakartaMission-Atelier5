package com.jakarta.udbl.jakartamission.business;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/pages/*")
public class SessionControlFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // On vérifie la clé "user" stockée dans WelcomeBean
        String userEmail = (String) httpRequest.getSession().getAttribute("user");

        if (userEmail == null) {
            // Si pas d'email en session, on renvoie à l'accueil
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/index.xhtml");
        } else {
            // Sinon on laisse passer
            chain.doFilter(request, response);
        }
    }

    @Override public void init(FilterConfig f) {}
    @Override public void destroy() {}
}