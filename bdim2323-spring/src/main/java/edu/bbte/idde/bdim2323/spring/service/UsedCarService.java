package edu.bbte.idde.bdim2323.spring.service;

import edu.bbte.idde.bdim2323.spring.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.spring.exception.DataAccessException;
import edu.bbte.idde.bdim2323.spring.model.UsedCar;

import java.util.Collection;

public interface UsedCarService {

    UsedCar addCar(UsedCar car) throws DataAccessException;

    UsedCar getCarById(Long id) throws CarNotFoundException, DataAccessException;

    Collection<UsedCar> getAllCars() throws DataAccessException;

    Collection<UsedCar> getCarsByBrand(String brand) throws DataAccessException;

    UsedCar updateCar(UsedCar car) throws CarNotFoundException, DataAccessException;

    void deleteCar(Long id) throws CarNotFoundException, DataAccessException;
}
