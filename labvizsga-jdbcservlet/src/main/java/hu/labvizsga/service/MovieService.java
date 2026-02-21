package hu.labvizsga.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import hu.labvizsga.dao.MovieDao;
import hu.labvizsga.model.Movie;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.List;

public class MovieService {

    private final MovieDao dao;
    private final HikariDataSource dataSource;

    public MovieService() {
        try {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:h2:~/moviesdb");
            config.setUsername("sa");
            config.setPassword("");
            this.dataSource = new HikariDataSource(config);

            Connection connection = dataSource.getConnection();
            this.dao = new MovieDao(connection);
            seedFromJson(connection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void seedFromJson(Connection connection) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());

            InputStream is = getClass().getClassLoader().getResourceAsStream("seed.json");
            Movie[] movies= mapper.readValue(is, Movie[].class);

            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO movies (title, release_date) VALUES (?, ?)"
            );
            for (Movie movie : movies) {
                ps.setString(1, movie.getTitle());
                ps.setDate(2, Date.valueOf(movie.getReleaseDate()));
                ps.executeUpdate();
            }
            ps.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Movie> findAll() {
        return dao.findAll();
    }

    public List<Movie> findByTitle(String title) {
        return dao.findByTitle(title);
    }
}
