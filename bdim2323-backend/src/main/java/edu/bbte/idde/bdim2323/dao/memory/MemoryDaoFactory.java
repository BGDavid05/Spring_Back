package edu.bbte.idde.bdim2323.dao.memory;

import edu.bbte.idde.bdim2323.dao.DaoFactory;
import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MemoryDaoFactory extends DaoFactory {

    private static final Logger LOG = LoggerFactory.getLogger(MemoryDaoFactory.class);
    private final UsedCarDao usedCarDao;

    public MemoryDaoFactory() {
        super();
        LOG.info("Creating InMemory DAO instance");
        this.usedCarDao = new InMemoryUsedCarDao();
    }

    @Override
    public UsedCarDao getUsedCarDao() {
        return usedCarDao;
    }
}