package edu.bbte.idde.bdim2323.spring.dao;

import edu.bbte.idde.bdim2323.spring.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.spring.exception.DataAccessException;
import edu.bbte.idde.bdim2323.spring.model.UsedCar;

import java.util.Collection;

public interface UsedCarDao {

    UsedCar save(UsedCar car) throws DataAccessException;

    UsedCar findById(Long id) throws CarNotFoundException, DataAccessException;

    Collection<UsedCar> findAll() throws DataAccessException;

    Collection<UsedCar> findByBrand(String brand) throws DataAccessException;

    UsedCar update(UsedCar car) throws CarNotFoundException, DataAccessException;

    void delete(Long id) throws CarNotFoundException, DataAccessException;
}
