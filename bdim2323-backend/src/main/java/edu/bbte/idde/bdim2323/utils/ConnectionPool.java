package edu.bbte.idde.bdim2323.utils;

import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.bdim2323.config.ConfigProvider;
import edu.bbte.idde.bdim2323.config.DatabaseConfig;

public class ConnectionPool {
    private static HikariDataSource dataSource;

    public static synchronized HikariDataSource getDataSource() {
        if (dataSource == null) {
            DatabaseConfig dbConfig = ConfigProvider.getConfig().getDatabase();

            dataSource = new HikariDataSource();
            dataSource.setDriverClassName(dbConfig.getDriver());
            dataSource.setJdbcUrl(dbConfig.getUrl());
            dataSource.setMaximumPoolSize(dbConfig.getPoolSize());
            dataSource.setUsername(dbConfig.getUsername());
            dataSource.setPassword(dbConfig.getPassword());
        }
        return dataSource;
    }
}