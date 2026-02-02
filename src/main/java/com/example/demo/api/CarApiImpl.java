package com.example.demo.api;

import com.example.api.CarApi;
import com.example.demo.service.CarService;
import com.example.model.CarDto;
import com.example.model.CarResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import java.util.UUID;

/**
 * The type Car api.
 */
@RestController
@RequiredArgsConstructor
public class CarApiImpl implements CarApi {

  private final CarService carService;

  @Override
  public ResponseEntity<CarResponse> createCar(CarDto carDto) {
    final CarResponse createdCar = carService.createCar(carDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdCar);
  }

  @Override
  public ResponseEntity<CarDto> updateCar(UUID id, CarDto carDto) {
    final CarDto updateCar = carService.updateCar(id, carDto);
    return ResponseEntity.ok(updateCar);
  }

  @Override
  public ResponseEntity<String> deleteCar(UUID id) {
    carService.deleteCar(id);
    return ResponseEntity.ok("deleted car successfully");
  }
}
