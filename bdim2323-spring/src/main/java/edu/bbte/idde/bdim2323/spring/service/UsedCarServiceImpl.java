package edu.bbte.idde.bdim2323.spring.service;

import edu.bbte.idde.bdim2323.spring.dao.UsedCarDao;
import edu.bbte.idde.bdim2323.spring.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.spring.exception.DataAccessException;
import edu.bbte.idde.bdim2323.spring.model.UsedCar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class UsedCarServiceImpl implements UsedCarService {

    private static final Logger LOG = LoggerFactory.getLogger(UsedCarServiceImpl.class);
    private final UsedCarDao dao;

    @Autowired
    public UsedCarServiceImpl(UsedCarDao dao) {
        this.dao = dao;
        LOG.info("UsedCarServiceImpl initialized with DAO: {}", dao.getClass().getSimpleName());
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
    public Collection<UsedCar> getCarsByBrand(String brand) throws DataAccessException {
        return dao.findByBrand(brand);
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
