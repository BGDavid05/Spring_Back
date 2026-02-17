package edu.bbte.idde.bdim2323.web.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.model.UsedCar;
import edu.bbte.idde.bdim2323.service.UsedCarService;
import edu.bbte.idde.bdim2323.service.UsedCarServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Collection;

@WebServlet("/api/cars")
public class CarApiServlet extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(CarApiServlet.class);
    private UsedCarService carService;
    private ObjectMapper objectMapper;

    @Override
    public void init() throws ServletException {
        // Initialize Service
        carService =  new UsedCarServiceImpl();

        // Initialize Jackson ObjectMapper with Java 8 date/time support
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        LOG.info("CarApiServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");

        try {
            if (idParam != null) {
                // Get single car by ID
                Long id = Long.parseLong(idParam);
                UsedCar car = carService.getCarById(id);

                resp.setStatus(HttpServletResponse.SC_OK);
                objectMapper.writeValue(resp.getWriter(), car);

                LOG.info("Retrieved car with ID: {}", id);
            } else {
                // Get all cars
                Collection<UsedCar> cars = carService.getAllCars();

                resp.setStatus(HttpServletResponse.SC_OK);
                objectMapper.writeValue(resp.getWriter(), cars);

                LOG.info("Retrieved {} cars", cars.size());
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Invalid ID format"));
            LOG.warn("Invalid ID format: {}", idParam);
        } catch (CarNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Car not found"));
            LOG.warn("Car not found with ID: {}", idParam);
        } catch (DataAccessException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Database error"));
            LOG.error("Data access error in GET request", e);
        } catch (IOException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Internal server error"));
            LOG.error("Error in GET request", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            // Parse JSON from request body
            UsedCar car = objectMapper.readValue(req.getReader(), UsedCar.class);

            // Validate car data
            if (car.getTitle() == null || car.getTitle().isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Title is required"));
                return;
            }
            if (car.getBrand() == null || car.getBrand().isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Brand is required"));
                return;
            }
            if (car.getPrice() <= 0) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Price must be positive"));
                return;
            }

            // Save car
            UsedCar savedCar = carService.addCar(car);

            resp.setStatus(HttpServletResponse.SC_CREATED);
            objectMapper.writeValue(resp.getWriter(), savedCar);

            LOG.info("Created new car with ID: {}", savedCar.getId());

        } catch (DataAccessException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Database error"));
            LOG.error("Data access error in POST request", e);
        } catch (IOException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Invalid JSON format"));
            LOG.error("Error in POST request", e);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");

        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("ID parameter is required"));
            return;
        }

        try {
            Long id = Long.parseLong(idParam);

            // Parse JSON from request body
            UsedCar car = objectMapper.readValue(req.getReader(), UsedCar.class);
            car.setId(id);

            // Update car
            UsedCar updatedCar = carService.updateCar(car);

            resp.setStatus(HttpServletResponse.SC_OK);
            objectMapper.writeValue(resp.getWriter(), updatedCar);

            LOG.info("Updated car with ID: {}", id);

        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Invalid ID format"));
            LOG.warn("Invalid ID format: {}", idParam);
        } catch (CarNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Car not found"));
            LOG.warn("Car not found with ID: {}", idParam);
        } catch (DataAccessException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Database error"));
            LOG.error("Data access error in PUT request", e);
        } catch (IOException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Invalid request"));
            LOG.error("Error in PUT request", e);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");

        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("ID parameter is required"));
            return;
        }

        try {
            Long id = Long.parseLong(idParam);

            carService.deleteCar(id);

            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);

            LOG.info("Deleted car with ID: {}", id);

        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Invalid ID format"));
            LOG.warn("Invalid ID format: {}", idParam);
        } catch (CarNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Car not found"));
            LOG.warn("Car not found with ID: {}", idParam);
        } catch (DataAccessException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorResponse("Database error"));
            LOG.error("Data access error in DELETE request", e);
        }
    }

    // Helper class for error responses
    private static class ErrorResponse {
        private final String error;

        public ErrorResponse(String error) {
            this.error = error;
        }

        public String getError() {
            return error;
        }
    }
}