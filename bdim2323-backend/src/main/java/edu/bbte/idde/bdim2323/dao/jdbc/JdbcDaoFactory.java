package edu.bbte.idde.bdim2323.dao.jdbc;

import edu.bbte.idde.bdim2323.dao.DaoFactory;
import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdbcDaoFactory extends DaoFactory {

    private static final Logger LOG = LoggerFactory.getLogger(JdbcDaoFactory.class);
    private final UsedCarDao usedCarDao;

    public JdbcDaoFactory() {
        super();
        LOG.info("Creating JDBC DAO instance");
        this.usedCarDao = new JdbcUsedCarDao();
    }

    @Override
    public UsedCarDao getUsedCarDao() {
        return usedCarDao;
    }
}
