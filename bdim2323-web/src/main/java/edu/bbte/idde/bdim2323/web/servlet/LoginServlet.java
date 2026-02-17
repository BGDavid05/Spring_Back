package edu.bbte.idde.bdim2323.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Servlet that handles user login.
 * Uses hardcoded credentials as per lab requirements.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(LoginServlet.class);

    // Hardcoded credentials (as required by the lab assignment)
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "admin1234";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Retrieve form parameters
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        LOG.info("Login attempt for username: {}", username);

        // Validate credentials
        if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
            // Credentials are valid - create session
            HttpSession session = req.getSession(true);  // Create new session if needed
            session.setAttribute("user", username);      // Store username in session
            session.setMaxInactiveInterval(30 * 60);     // Session timeout: 30 minutes

            LOG.info("User {} logged in successfully", username);

            // Redirect to protected car list page
            resp.sendRedirect(req.getContextPath() + "/cars");

        } else {
            // Invalid credentials
            LOG.warn("Failed login attempt for username: {}", username);

            // Redirect back to login page with error parameter
            resp.sendRedirect(req.getContextPath() + "/login.html?error=true");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Redirect GET requests to login page
        log(req.getContextPath());
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }
}