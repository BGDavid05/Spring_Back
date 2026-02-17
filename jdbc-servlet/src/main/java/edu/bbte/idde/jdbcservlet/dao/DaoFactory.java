package edu.bbte.idde.jdbcservlet.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class DaoFactory {

    private static final Logger LOG = LoggerFactory.getLogger(DaoFactory.class);

    private static DaoFactory instance;

    public abstract UserDao createUserDao();

    public static synchronized DaoFactory getInstance() {
        if (instance == null) {
            Properties properties = new Properties();
            try (InputStream input = DaoFactory.class.getClassLoader()
                    .getResourceAsStream("application.properties")) {
                if (input == null) {
                    LOG.error("application.properties not found on classpath");
                    throw new RuntimeException("application.properties not found");
                }
                properties.load(input);
            } catch (IOException e) {
                LOG.error("Failed to load application.properties", e);
                throw new RuntimeException("Failed to load application.properties", e);
            }

            String implementation = properties.getProperty("dao.implementation", "jdbc");

            String factoryClassName;
            if ("jdbc".equals(implementation)) {
                factoryClassName = "edu.bbte.idde.jdbcservlet.dao.jdbc.JdbcDaoFactory";
            } else if ("memory".equals(implementation)) {
                factoryClassName = "edu.bbte.idde.jdbcservlet.dao.memory.MemoryDaoFactory";
            } else {
                throw new RuntimeException("Unknown dao.implementation: " + implementation);
            }

            LOG.info("Creating DaoFactory instance: {}", factoryClassName);
            try {
                instance = (DaoFactory) Class.forName(factoryClassName)
                        .getDeclaredConstructor()
                        .newInstance();
            } catch (ReflectiveOperationException e) {
                LOG.error("Failed to instantiate DaoFactory", e);
                throw new RuntimeException("Failed to create DaoFactory", e);
            }
        }
        return instance;
    }
}
