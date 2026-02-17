package edu.bbte.idde.jdbcservlet.dao.jdbc;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.jdbcservlet.dao.DaoFactory;
import edu.bbte.idde.jdbcservlet.dao.UserDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class JdbcDaoFactory extends DaoFactory {

    private static final Logger LOG = LoggerFactory.getLogger(JdbcDaoFactory.class);

    private final DataSource dataSource;

    public JdbcDaoFactory() {
        Properties properties = new Properties();
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            LOG.error("Failed to load application.properties for DataSource config", e);
        }

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(properties.getProperty("jdbc.url", "jdbc:h2:mem:gyakorlas;DB_CLOSE_DELAY=-1"));
        config.setDriverClassName(properties.getProperty("jdbc.driver", "org.h2.Driver"));
        config.setUsername(properties.getProperty("jdbc.username", "sa"));
        config.setPassword(properties.getProperty("jdbc.password", ""));
        config.setMaximumPoolSize(
                Integer.parseInt(properties.getProperty("jdbc.pool.size", "5"))
        );

        this.dataSource = new HikariDataSource(config);
        LOG.info("HikariCP DataSource initialized");
    }

    public DataSource getDataSource() {
        return dataSource;
    }

    @Override
    public UserDao createUserDao() {
        return new JdbcUserDao(dataSource);
    }
}
