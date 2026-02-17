package edu.bbte.idde.bdim2323.spring.controller;

import edu.bbte.idde.bdim2323.spring.dto.UsedCarRequestDto;
import edu.bbte.idde.bdim2323.spring.dto.UsedCarResponseDto;
import edu.bbte.idde.bdim2323.spring.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.spring.exception.DataAccessException;
import edu.bbte.idde.bdim2323.spring.mapper.UsedCarMapper;
import edu.bbte.idde.bdim2323.spring.model.UsedCar;
import edu.bbte.idde.bdim2323.spring.service.UsedCarService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cars")
public class UsedCarController {

    private static final Logger LOG = LoggerFactory.getLogger(UsedCarController.class);
    private final UsedCarService carService;
    private final UsedCarMapper carMapper;

    @Autowired
    public UsedCarController(UsedCarService carService, UsedCarMapper carMapper) {
        this.carService = carService;
        this.carMapper = carMapper;
    }

    @GetMapping
    public ResponseEntity<Collection<UsedCarResponseDto>> getAllCars(
            @RequestParam(required = false) String brand) throws DataAccessException {
        LOG.info("GET /api/cars - Fetching cars (brand: {})", brand);
        Collection<UsedCar> cars;
        if (brand != null && !brand.isEmpty()) {
            cars = carService.getCarsByBrand(brand);
        } else {
            cars = carService.getAllCars();
        }
        Collection<UsedCarResponseDto> response = cars.stream()
                .map(carMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsedCarResponseDto> getCarById(@PathVariable Long id)
            throws CarNotFoundException, DataAccessException {
        LOG.info("GET /api/cars/{} - Fetching car by ID", id);
        UsedCar car = carService.getCarById(id);
        return ResponseEntity.ok(carMapper.toResponseDto(car));
    }

    @PostMapping
    public ResponseEntity<UsedCarResponseDto> createCar(@Valid @RequestBody UsedCarRequestDto requestDto)
            throws DataAccessException {
        LOG.info("POST /api/cars - Creating new car");
        UsedCar car = carMapper.toModel(requestDto);
        UsedCar savedCar = carService.addCar(car);
        return ResponseEntity.status(HttpStatus.CREATED).body(carMapper.toResponseDto(savedCar));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsedCarResponseDto> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody UsedCarRequestDto requestDto)
            throws CarNotFoundException, DataAccessException {
        LOG.info("PUT /api/cars/{} - Updating car", id);
        UsedCar car = carMapper.toModel(requestDto, id);
        UsedCar updatedCar = carService.updateCar(car);
        return ResponseEntity.ok(carMapper.toResponseDto(updatedCar));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id)
            throws CarNotFoundException, DataAccessException {
        LOG.info("DELETE /api/cars/{} - Deleting car", id);
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }
}
