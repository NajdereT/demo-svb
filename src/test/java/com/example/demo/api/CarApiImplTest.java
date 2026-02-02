package com.example.demo.api;

import com.example.demo.service.CarService;
import com.example.model.CarDto;
import com.example.model.CarResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


/**
 * The type Car api impl test.
 */
@ExtendWith(MockitoExtension.class)
public class CarApiImplTest {

  @Mock
  private CarService carService;

  @InjectMocks
  private CarApiImpl carApi;

  private CarDto sampleCar;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    sampleCar = new CarDto();
    sampleCar.setMake("BMW");
    sampleCar.setModel("3 Series");
    sampleCar.setVersion("Turbo");
    sampleCar.setNumberOfDoors("5");
    sampleCar.setHp("245");
    sampleCar.setGrossPrice("45000");
    sampleCar.setNettPrice("38000");
  }

  /**
   * Test create car.
   */
  @Test
  void testCreateCar() {
    final CarResponse carResponse = new CarResponse();
    carResponse.setMake(sampleCar.getMake());
    when(carService.createCar(sampleCar)).thenReturn(carResponse);

    final ResponseEntity<CarResponse> response = carApi.createCar(sampleCar);

    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    assertEquals(sampleCar.getMake(), response.getBody().getMake());
    verify(carService, times(1)).createCar(sampleCar);
  }

  /**
   * Test update car.
   */
  @Test
  void testUpdateCar() {
    final UUID id = UUID.randomUUID();
    when(carService.updateCar(id, sampleCar)).thenReturn(sampleCar);

    final ResponseEntity<CarDto> response = carApi.updateCar(id, sampleCar);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(sampleCar, response.getBody());
    verify(carService, times(1)).updateCar(id, sampleCar);
  }

  /**
   * Test delete car.
   */
  @Test
  void testDeleteCar() {
    final UUID id = UUID.randomUUID();

    final ResponseEntity<String> response = carApi.deleteCar(id);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals("deleted car successfully", response.getBody());
    verify(carService, times(1)).deleteCar(id);
  }
}

