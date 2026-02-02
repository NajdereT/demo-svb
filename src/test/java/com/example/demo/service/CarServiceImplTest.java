package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.demo.mapper.CarMapper;
import com.example.demo.model.CarEntity;
import com.example.demo.repository.CarRepository;
import com.example.demo.service.impl.CarServiceImpl;
import com.example.model.CarDto;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * The type Car service impl test.
 */
@ExtendWith(MockitoExtension.class)
public class CarServiceImplTest {

  @Mock
  private CarRepository carRepository;

  @Mock
  private CarMapper carMapper;

  @InjectMocks
  private CarServiceImpl carService;

  private CarDto carDto;
  private CarEntity carEntity;
  private UUID id;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    id = UUID.randomUUID();
    carDto = new CarDto();
    carDto.setMake("BMW");
    carDto.setModel("3 Series");
    carDto.setVersion("Turbo");
    carDto.setNumberOfDoors("5");
    carDto.setHp("245");
    carDto.setGrossPrice("45000");
    carDto.setNettPrice("38000");

    carEntity = new CarEntity();
    carEntity.setMake("BMW");
    carEntity.setModel("3 Series");
    carEntity.setVersion("Turbo");
    carEntity.setNumberOfDoors("5");
    carEntity.setHp("245");
    carEntity.setGrossPrice("45000");
    carEntity.setNettPrice("38000");
  }

  /**
   * Test create car.
   */
  @Test
  void testCreateCar() {
    when(carMapper.toEntity(carDto)).thenReturn(carEntity);
    carService.createCar(carDto);

    verify(carRepository, times(1)).save(carEntity);
  }

  /**
   * Test update car.
   */
  @Test
  void testUpdateCar() {
    when(carRepository.findById(id.toString())).thenReturn(Optional.of(carEntity));
    when(carMapper.updateCarFromDto(carDto, carEntity)).thenReturn(carEntity);

    final CarDto result = carService.updateCar(id, carDto);

    assertEquals(carDto, result);
    verify(carRepository, times(1)).save(carEntity);
  }

  /**
   * Test delete car.
   */
  @Test
  void testDeleteCar() {
    carService.deleteCar(id);

    verify(carRepository, times(1)).deleteById(id.toString());
  }
}