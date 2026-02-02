package com.example.demo.service.impl;

import com.example.demo.mapper.CarMapper;
import com.example.demo.model.CarEntity;
import com.example.demo.repository.CarRepository;
import com.example.demo.service.CarService;
import com.example.model.CarDto;
import com.example.model.CarResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;

/**
 * The type Car service.
 */
@Service
@Slf4j
public class CarServiceImpl implements CarService {

  private final CarRepository carRepository;
  private final CarMapper carMapper;

  /**
   * Instantiates a new Car service.
   *
   * @param carMapper     the car mapper
   * @param carRepository the car repository
   */
  public CarServiceImpl(CarMapper carMapper, CarRepository carRepository) {
    this.carMapper = carMapper;
    this.carRepository = carRepository;
  }

  @Override
  public CarResponse createCar(CarDto car) {
    final CarEntity carEntity = carMapper.toEntity(car);
    carRepository.save(carEntity);

    log.atInfo().log("created car successfully");
    return carMapper.toResponse(carEntity);
  }

  @Override
  public CarDto updateCar(UUID id, CarDto car) {
    final CarEntity carEntity = carRepository.findById(id.toString())
        .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    carRepository.save(carRepository.save(carMapper.updateCarFromDto(car, carEntity)));
    log.atInfo().log("Updated car successfully");
    return car;
  }

  @Override
  public void deleteCar(UUID id) {
    carRepository.deleteById(String.valueOf(id));
  }
}
