package edu.bbte.idde.bdim2323.dao;

import edu.bbte.idde.bdim2323.model.UsedCar;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import java.util.Collection;

public interface UsedCarDao {

    UsedCar save(UsedCar car) throws DataAccessException;

    UsedCar findById(Long id) throws CarNotFoundException, DataAccessException;

    Collection<UsedCar> findAll() throws DataAccessException;

    UsedCar update(UsedCar car) throws CarNotFoundException, DataAccessException;

    void delete(Long id) throws CarNotFoundException, DataAccessException;
}