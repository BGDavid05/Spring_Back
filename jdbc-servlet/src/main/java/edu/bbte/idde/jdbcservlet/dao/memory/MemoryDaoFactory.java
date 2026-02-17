package edu.bbte.idde.jdbcservlet.dao.memory;

import edu.bbte.idde.jdbcservlet.dao.DaoFactory;
import edu.bbte.idde.jdbcservlet.dao.UserDao;

public class MemoryDaoFactory extends DaoFactory {

    private final InMemoryUserDao inMemoryUserDao = new InMemoryUserDao();

    @Override
    public UserDao createUserDao() {
        return inMemoryUserDao;
    }
}
