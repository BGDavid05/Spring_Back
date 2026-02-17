package edu.bbte.idde.jdbcservlet.service;

import edu.bbte.idde.jdbcservlet.dao.DaoFactory;
import edu.bbte.idde.jdbcservlet.dao.UserDao;
import edu.bbte.idde.jdbcservlet.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class UserServiceImpl implements UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserDao userDao;

    public UserServiceImpl() {
        this.userDao = DaoFactory.getInstance().createUserDao();
        LOG.info("UserServiceImpl initialized");
    }

    @Override
    public List<User> findAll() {
        LOG.info("Service: finding all users");
        return userDao.findAll();
    }

    @Override
    public User create(User user) {
        LOG.info("Service: creating user {}", user.getName());
        return userDao.create(user);
    }

    @Override
    public List<User> findByAgeRange(int minAge, int maxAge) {
        LOG.info("Service: finding users in age range {} - {}", minAge, maxAge);
        return userDao.findByAgeRange(minAge, maxAge);
    }

    @Override
    public boolean deleteByEmail(String email) {
        LOG.info("Service: deleting user with email {}", email);
        return userDao.deleteByEmail(email);
    }

    @Override
    public User findByEmail(String email) {
        LOG.info("Service: finding user by email {}", email);
        return userDao.findByEmail(email);
    }
}
