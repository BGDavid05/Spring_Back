package edu.bbte.idde.bdim2323.config;

public class AppConfig {
    private DaoConfig dao;
    private DatabaseConfig database;

    public DaoConfig getDao() {
        return dao;
    }

    public void setDao(DaoConfig dao) {
        this.dao = dao;
    }

    public DatabaseConfig getDatabase() {
        return database;
    }

    public void setDatabase(DatabaseConfig database) {
        this.database = database;
    }
}