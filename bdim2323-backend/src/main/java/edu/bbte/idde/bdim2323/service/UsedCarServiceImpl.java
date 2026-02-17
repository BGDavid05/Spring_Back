package edu.bbte.idde.bdim2323.service;

import edu.bbte.idde.bdim2323.dao.DaoFactory;
import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.model.UsedCar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collection;

public class UsedCarServiceImpl implements UsedCarService {

    private static final Logger LOG = LoggerFactory.getLogger(UsedCarServiceImpl.class);
    private final UsedCarDao dao;

    public UsedCarServiceImpl() {
        this.dao = DaoFactory.getInstance().getUsedCarDao();
        LOG.info("UsedCarServiceImpl initialized");
    }

    @Override
    public UsedCar addCar(UsedCar car) throws DataAccessException {
        validateCar(car);
        UsedCar savedCar = dao.save(car);
        LOG.info("Car added with ID: {}", savedCar.getId());
        return savedCar;
    }

    @Override
    public UsedCar getCarById(Long id) throws CarNotFoundException, DataAccessException {
        return dao.findById(id);
    }

    @Override
    public Collection<UsedCar> getAllCars() throws DataAccessException {
        return dao.findAll();
    }

    @Override
    public UsedCar updateCar(UsedCar car) throws CarNotFoundException, DataAccessException {
        validateCar(car);
        return dao.update(car);
    }

    @Override
    public void deleteCar(Long id) throws CarNotFoundException, DataAccessException {
        dao.delete(id);
    }

    private void validateCar(UsedCar car) {
        if (car.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        if (car.getYear() < 1900 || car.getYear() > 2025) {
            throw new IllegalArgumentException("Invalid year");
        }
        if (car.getKilometers() < 0) {
            throw new IllegalArgumentException("Kilometers cannot be negative");
        }
    }
}