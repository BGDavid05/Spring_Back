package edu.bbte.idde.jdbcservlet.servlet;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Template;
import edu.bbte.idde.jdbcservlet.service.UserService;
import edu.bbte.idde.jdbcservlet.service.UserServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/users")
public class UserListServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(UserListServlet.class);

    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("GET /users (HTML page)");

        Handlebars handlebars = new Handlebars();
        Template template = handlebars.compile("templates/userlist");

        Map<String, Object> context = new HashMap<>();
        context.put("users", userService.findAll());

        String html = template.apply(context);
        resp.setContentType("text/html");
        resp.getWriter().write(html);
    }
}
