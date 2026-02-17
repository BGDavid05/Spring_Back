package edu.bbte.idde.jdbcservlet.dao;

import edu.bbte.idde.jdbcservlet.model.User;

import java.util.List;

public interface UserDao {

    List<User> findAll();

    User create(User user);

    List<User> findByAgeRange(int minAge, int maxAge);

    boolean deleteByEmail(String email);

    User findByEmail(String email);
}
