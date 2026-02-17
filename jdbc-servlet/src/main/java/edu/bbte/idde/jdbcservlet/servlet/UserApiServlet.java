package edu.bbte.idde.jdbcservlet.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.jdbcservlet.model.User;
import edu.bbte.idde.jdbcservlet.service.UserService;
import edu.bbte.idde.jdbcservlet.service.UserServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/api/users")
public class UserApiServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(UserApiServlet.class);

    private final UserService userService = new UserServiceImpl();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("GET /api/users");
        resp.setContentType("application/json");

        String email = req.getParameter("email");
        if (email != null && !email.isEmpty()) {
            User user = userService.findByEmail(email);
            if (user == null) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                objectMapper.writeValue(resp.getOutputStream(), Map.of("error", "User not found"));
                return;
            }
            objectMapper.writeValue(resp.getOutputStream(), user);
            return;
        }

        String minAgeParam = req.getParameter("minAge");
        String maxAgeParam = req.getParameter("maxAge");
        if (minAgeParam != null && maxAgeParam != null) {
            int minAge = Integer.parseInt(minAgeParam);
            int maxAge = Integer.parseInt(maxAgeParam);
            List<User> users = userService.findByAgeRange(minAge, maxAge);
            objectMapper.writeValue(resp.getOutputStream(), users);
            return;
        }

        List<User> users = userService.findAll();
        objectMapper.writeValue(resp.getOutputStream(), users);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("POST /api/users");
        resp.setContentType("application/json");

        try {
            User user = objectMapper.readValue(req.getReader(), User.class);
            if (user.getName() == null || user.getName().isEmpty()
                    || user.getEmail() == null || user.getEmail().isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getOutputStream(),
                        Map.of("error", "Name and email are required"));
                return;
            }
            User created = userService.create(user);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            objectMapper.writeValue(resp.getOutputStream(), created);
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getOutputStream(),
                    Map.of("error", "Invalid request body"));
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("DELETE /api/users");
        String email = req.getParameter("email");
        if (email == null || email.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        boolean deleted = userService.deleteByEmail(email);
        if (deleted) {
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } else {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
