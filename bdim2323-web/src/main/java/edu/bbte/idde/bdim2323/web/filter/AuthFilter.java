package edu.bbte.idde.bdim2323.web.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebFilter("/cars")
public class AuthFilter extends HttpFilter {

    private static final Logger LOG = LoggerFactory.getLogger(AuthFilter.class);

    @Override
    public void doFilter(HttpServletRequest req, HttpServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        // Get existing session (don't create new one)
        HttpSession session = req.getSession(false);

        // Check if user is logged in (session exists and has "user" attribute)
        boolean isLoggedIn = session != null && session.getAttribute("user") != null;

        if (isLoggedIn) {
            // User is authenticated, allow request to continue to servlet
            LOG.info("User {} accessing protected resource: {}",
                    session.getAttribute("user"), req.getRequestURI());
            chain.doFilter(req, resp);
        } else {
            // User not authenticated, redirect to login page
            LOG.warn("Unauthorized access attempt to: {}", req.getRequestURI());
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        LOG.info("AuthFilter initialized");
    }

    @Override
    public void destroy() {
        LOG.info("AuthFilter destroyed");
    }
}