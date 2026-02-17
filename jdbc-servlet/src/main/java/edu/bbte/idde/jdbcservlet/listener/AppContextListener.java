package edu.bbte.idde.jdbcservlet.listener;

import edu.bbte.idde.jdbcservlet.dao.DaoFactory;
import edu.bbte.idde.jdbcservlet.dao.UserDao;
import edu.bbte.idde.jdbcservlet.dao.jdbc.JdbcDaoFactory;
import edu.bbte.idde.jdbcservlet.model.User;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@WebListener
public class AppContextListener implements ServletContextListener {

    private static final Logger LOG = LoggerFactory.getLogger(AppContextListener.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        LOG.info("Application context initializing...");

        createTables();

        UserDao userDao = DaoFactory.getInstance().createUserDao();
        userDao.create(new User(null, "Alice Smith", "alice@example.com", 25));
        userDao.create(new User(null, "Bob Johnson", "bob@example.com", 30));
        userDao.create(new User(null, "Carol White", "carol@example.com", 22));
        userDao.create(new User(null, "Dave Brown", "dave@example.com", 35));
        userDao.create(new User(null, "Eve Davis", "eve@example.com", 28));
        LOG.info("Inserted 5 test users");

        LOG.info("Application context initialized");
    }

    private void createTables() {
        DaoFactory factory = DaoFactory.getInstance();
        if (factory instanceof JdbcDaoFactory jdbcFactory) {
            DataSource dataSource = jdbcFactory.getDataSource();
            try (Connection conn = dataSource.getConnection();
                 Statement stmt = conn.createStatement()) {
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS users ("
                                + "id BIGINT AUTO_INCREMENT PRIMARY KEY, "
                                + "name VARCHAR(255) NOT NULL, "
                                + "email VARCHAR(255) NOT NULL UNIQUE, "
                                + "age INT NOT NULL"
                                + ")"
                );
                LOG.info("Table 'users' created successfully");
            } catch (SQLException e) {
                LOG.error("Failed to create tables", e);
            }
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        LOG.info("Application context destroyed");
    }
}
