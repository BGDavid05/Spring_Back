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
 * Servlet that handles user logout.
 * Invalidates the session and redirects to login page.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(LogoutServlet.class);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get existing session (if any)
        HttpSession session = req.getSession(false);

        if (session != null) {
            String username = (String) session.getAttribute("user");

            // Invalidate session (destroy it)
            session.invalidate();

            LOG.info("User {} logged out successfully", username);
        }

        // Redirect to login page
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Also handle GET requests (in case someone navigates directly)
        doPost(req, resp);
    }
}