package hu.labvizsga.servlet;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Template;
import hu.labvizsga.model.Movie;
import hu.labvizsga.service.MovieService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/movies")
public class MovieServlet extends HttpServlet {

    private final MovieService movieService = new MovieService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String title = req.getParameter("title");

        List<Movie> movies;
        if (title != null && !title.isBlank()) {
            movies = movieService.findByTitle(title);
        } else {
            movies = movieService.findAll();
        }

        Handlebars handlebars = new Handlebars();
        Template template = handlebars.compile("templates/movieList");

        Map<String, Object> context = new HashMap<>();
        context.put("movies", movies);

        String html = template.apply(context);
        resp.setContentType("text/html");
        resp.getWriter().write(html);
    }
}
