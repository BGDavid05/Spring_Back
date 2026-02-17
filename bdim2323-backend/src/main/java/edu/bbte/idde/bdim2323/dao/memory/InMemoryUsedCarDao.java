package edu.bbte.idde.bdim2323.dao.memory;

import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.model.UsedCar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUsedCarDao implements UsedCarDao {
    private static final Logger LOG = LoggerFactory.getLogger(InMemoryUsedCarDao.class);
    private final Map<Long, UsedCar> storage = new ConcurrentHashMap<>();
    private Long currentId = 1L;

    @Override
    public UsedCar save(UsedCar car) throws DataAccessException {
        car.setId(currentId++);
        storage.put(car.getId(), car);
        return car;
    }

    @Override
    public UsedCar findById(Long id) throws CarNotFoundException, DataAccessException {
        UsedCar car = storage.get(id);
        if (car == null) {
            LOG.warn("Car not found in memory with ID: {}", id);
            throw new CarNotFoundException(id);
        }
        return car;
    }

    @Override
    public Collection<UsedCar> findAll() throws DataAccessException {
        LOG.info("Retrieved {} cars from memory", storage.size());
        return storage.values();
    }

    @Override
    public UsedCar update(UsedCar car) throws CarNotFoundException, DataAccessException {
        if (!storage.containsKey(car.getId())) {
            LOG.warn("Cannot update - car not found in memory with ID: {}", car.getId());
            throw new CarNotFoundException(car.getId());
        }
        storage.put(car.getId(), car);
        return car;
    }

    @Override
    public void delete(Long id) throws CarNotFoundException, DataAccessException {
        if (!storage.containsKey(id)) {
            LOG.warn("Cannot delete - car not found in memory with ID: {}", id);
            throw new CarNotFoundException(id);
        }
        storage.remove(id);
    }
}