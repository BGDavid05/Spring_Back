package edu.bbte.idde.bdim2323.dao;

import edu.bbte.idde.bdim2323.config.ConfigProvider;
import edu.bbte.idde.bdim2323.dao.jdbc.JdbcDaoFactory;
import edu.bbte.idde.bdim2323.dao.memory.MemoryDaoFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class DaoFactory {
    private static final Logger LOG = LoggerFactory.getLogger(DaoFactory.class);

    private static DaoFactory instance;

    public static synchronized DaoFactory getInstance() {
        if (instance == null) {
            String daoType = ConfigProvider.getConfig().getDao().getType();

            LOG.info("Initializing DAO Factory with type: {}", daoType);

            if ("jdbc".equalsIgnoreCase(daoType)) {
                instance = new JdbcDaoFactory();
                LOG.info("JDBC DAO Factory created");
            } else {
                instance = new MemoryDaoFactory();
                LOG.info("Memory DAO Factory created");
            }
        }
        return instance;
    }

    public abstract UsedCarDao getUsedCarDao();
}