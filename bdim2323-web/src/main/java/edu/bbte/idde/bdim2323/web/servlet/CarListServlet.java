package edu.bbte.idde.bdim2323.web.servlet;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.ClassPathTemplateLoader;
import com.github.jknack.handlebars.io.TemplateLoader;
import edu.bbte.idde.bdim2323.dao.DaoFactory;
import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.model.UsedCar;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@WebServlet("/cars")
public class CarListServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(CarListServlet.class);
    private transient UsedCarDao carDao;
    private transient Handlebars handlebars;

    @Override
    public void init() throws ServletException {
        // Initialize DAO from factory
        carDao = DaoFactory.getInstance().getUsedCarDao();

        // Initialize Handlebars template engine
        // Templates are in src/main/resources/templates/ with .hbs extension
        TemplateLoader loader = new ClassPathTemplateLoader("/templates", ".hbs");
        handlebars = new Handlebars(loader);

        LOG.info("CarListServlet initialized with Handlebars template engine");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // AuthFilter already checked authentication, so user is guaranteed to be logged in
        String username = (String) req.getSession().getAttribute("user");

        try {
            // Retrieve all cars from DAO
            Collection<UsedCar> cars = carDao.findAll();

            Map<String, Object> model = new ConcurrentHashMap<>();
            model.put("cars", cars);
            model.put("username", username);
            model.put("contextPath", req.getContextPath());

            // Compile and render Handlebars template
            Template template = handlebars.compile("carlist");
            String html = template.apply(model);

            // Send HTML response
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write(html);

            LOG.info("Rendered car list with {} cars for user: {}", cars.size(), username);

        } catch (DataAccessException e) {
            LOG.error("Data access error loading car list", e);
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error. Please try again later.");
        } catch (IOException e) {
            LOG.error("Error rendering car list page", e);
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error loading car list. Please try again later.");
        }
    }
}