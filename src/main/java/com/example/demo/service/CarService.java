package com.example.demo.service;

import com.example.model.CarDto;

import com.example.model.CarResponse;
import java.util.UUID;

/**
 * The interface Car service.
 */
public interface CarService {

  /**
   * Create car car dto.
   *
   * @param car the car
   * @return the car dto
   */
  CarResponse createCar(CarDto car);

  /**
   * Update car car dto.
   *
   * @param id  the id
   * @param car the car
   * @return the car dto
   */
  CarDto updateCar(UUID id, CarDto car);

  /**
   * Delete car.
   *
   * @param id the id
   */
  void deleteCar(UUID id);

}
