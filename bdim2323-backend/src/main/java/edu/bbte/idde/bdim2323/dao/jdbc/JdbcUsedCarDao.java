package edu.bbte.idde.bdim2323.dao.jdbc;

import edu.bbte.idde.bdim2323.dao.UsedCarDao;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.model.UsedCar;
import edu.bbte.idde.bdim2323.utils.ConnectionPool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;

public class JdbcUsedCarDao implements UsedCarDao {

    private static final Logger LOG = LoggerFactory.getLogger(JdbcUsedCarDao.class);

    private Connection getConnection() throws SQLException {
        return ConnectionPool.getDataSource().getConnection();
    }

    @Override
    public UsedCar save(UsedCar car) throws DataAccessException {
        LOG.info("Saving car: {}", car.getTitle());
        String sql = "INSERT INTO used_cars (title, brand, year, price, kilometers, upload_date) "
                + "VALUES (?, ?, ?, ?, ?, ?) RETURNING id";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, car.getTitle());
            stmt.setString(2, car.getBrand());
            stmt.setInt(3, car.getYear());
            stmt.setDouble(4, car.getPrice());
            stmt.setInt(5, car.getKilometers());
            stmt.setDate(6, Date.valueOf(car.getUploadDate()));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                car.setId(rs.getLong("id"));
                LOG.info("Car saved successfully with ID: {}", car.getId());
            }

            return car;

        } catch (SQLException e) {
            LOG.error("Error saving car to database", e);
            throw new DataAccessException("Failed to save car", e);
        }
    }

    @Override
    public UsedCar findById(Long id) throws CarNotFoundException, DataAccessException {
        LOG.info("Finding car by ID: {}", id);
        String sql = "SELECT * FROM used_cars WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                UsedCar car = extractCarFromResultSet(rs);
                LOG.info("Car found: {}", car.getTitle());
                return car;
            } else {
                LOG.warn("Car not found with ID: {}", id);
                throw new CarNotFoundException(id);
            }

        } catch (SQLException e) {
            LOG.error("Error finding car by id: {}", id, e);
            throw new DataAccessException("Failed to find car by id", e);
        }
    }

    @Override
    public Collection<UsedCar> findAll() throws DataAccessException {
        LOG.info("Retrieving all cars");
        String sql = "SELECT * FROM used_cars ORDER BY id";
        Collection<UsedCar> cars = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                cars.add(extractCarFromResultSet(rs));
            }

            LOG.info("Retrieved {} cars", cars.size());
            return cars;

        } catch (SQLException e) {
            LOG.error("Error retrieving all cars", e);
            throw new DataAccessException("Failed to retrieve cars", e);
        }
    }

    @Override
    public UsedCar update(UsedCar car) throws CarNotFoundException, DataAccessException {
        LOG.info("Updating car with ID: {}", car.getId());
        findById(car.getId());

        String sql = "UPDATE used_cars SET title = ?, brand = ?, year = ?, "
                + "price = ?, kilometers = ?, upload_date = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, car.getTitle());
            stmt.setString(2, car.getBrand());
            stmt.setInt(3, car.getYear());
            stmt.setDouble(4, car.getPrice());
            stmt.setInt(5, car.getKilometers());
            stmt.setDate(6, Date.valueOf(car.getUploadDate()));
            stmt.setLong(7, car.getId());

            int rowsAffected = stmt.executeUpdate();
            LOG.info("Car updated successfully. Rows affected: {}", rowsAffected);
            return car;

        } catch (SQLException e) {
            LOG.error("Error updating car with ID: {}", car.getId(), e);
            throw new DataAccessException("Failed to update car", e);
        }
    }

    @Override
    public void delete(Long id) throws CarNotFoundException, DataAccessException {
        LOG.info("Deleting car with ID: {}", id);
        findById(id);

        String sql = "DELETE FROM used_cars WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            int rowsAffected = stmt.executeUpdate();
            LOG.info("Car deleted successfully. Rows affected: {}", rowsAffected);

        } catch (SQLException e) {
            LOG.error("Error deleting car with ID: {}", id, e);
            throw new DataAccessException("Failed to delete car", e);
        }
    }

    private UsedCar extractCarFromResultSet(ResultSet rs) throws SQLException {
        UsedCar car = new UsedCar();
        car.setId(rs.getLong("id"));
        car.setTitle(rs.getString("title"));
        car.setBrand(rs.getString("brand"));
        car.setYear(rs.getInt("year"));
        car.setPrice(rs.getDouble("price"));
        car.setKilometers(rs.getInt("kilometers"));
        car.setUploadDate(rs.getDate("upload_date").toLocalDate());
        return car;
    }
}