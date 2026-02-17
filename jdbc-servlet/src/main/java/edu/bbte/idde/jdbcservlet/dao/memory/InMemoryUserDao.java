package edu.bbte.idde.jdbcservlet.dao.memory;

import edu.bbte.idde.jdbcservlet.dao.UserDao;
import edu.bbte.idde.jdbcservlet.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryUserDao implements UserDao {

    private final ConcurrentHashMap<Long, User> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public User create(User user) {
        Long id = idGenerator.getAndIncrement();
        user.setId(id);
        storage.put(id, user);
        return user;
    }

    @Override
    public List<User> findByAgeRange(int minAge, int maxAge) {
        return storage.values().stream()
                .filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge)
                .toList();

    }

    @Override
    public boolean deleteByEmail(String email) {
        return storage.values().removeIf(u -> u.getEmail().equals(email));

    }

    @Override
    public User findByEmail(String email) {
        return storage.values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }
}
