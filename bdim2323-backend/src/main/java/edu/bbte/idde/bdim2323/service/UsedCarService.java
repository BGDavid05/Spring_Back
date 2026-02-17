package edu.bbte.idde.bdim2323.service;

import edu.bbte.idde.bdim2323.model.UsedCar;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import java.util.Collection;

public interface UsedCarService {

    UsedCar addCar(UsedCar car) throws DataAccessException;

    UsedCar getCarById(Long id) throws CarNotFoundException, DataAccessException;

    Collection<UsedCar> getAllCars() throws DataAccessException;

    UsedCar updateCar(UsedCar car) throws CarNotFoundException, DataAccessException;

    void deleteCar(Long id) throws CarNotFoundException, DataAccessException;
}