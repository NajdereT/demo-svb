package com.example.demo.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.example.demo.model.CarEntity;
import com.example.model.CarDto;
import com.example.model.CarResponse;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

/**
 * The type Car mapper test.
 */
public class CarMapperTest {

  private final CarMapper mapper = Mappers.getMapper(CarMapper.class);

  /**
   * Test to entity.
   */
  @Test
  void testToEntity() {
    final CarDto dto = new CarDto();
    dto.setMake("BMW");
    dto.setModel("3 Series");
    dto.setVersion("Turbo");
    dto.setNumberOfDoors("5");
    dto.setHp("245");
    dto.setGrossPrice("45000");
    dto.setNettPrice("38000");

    final CarEntity entity = mapper.toEntity(dto);

    assertEquals(dto.getMake(), entity.getMake());
    assertEquals(dto.getModel(), entity.getModel());
    assertEquals(dto.getVersion(), entity.getVersion());
    assertEquals(dto.getNumberOfDoors(), entity.getNumberOfDoors());
    assertEquals(dto.getHp(), entity.getHp());
    assertEquals(dto.getGrossPrice(), entity.getGrossPrice());
    assertEquals(dto.getNettPrice(), entity.getNettPrice());
    assertNull(entity.getId());
  }

  /**
   * Test update car from dto.
   */
  @Test
  void testUpdateCarFromDto() {
    final CarEntity entity = new CarEntity();
    entity.setId("123");
    entity.setMake("Old Make");

    final CarDto dto = new CarDto();
    dto.setMake("New Make");

    final CarEntity updated = mapper.updateCarFromDto(dto, entity);

    assertEquals("New Make", updated.getMake());
    assertEquals("123", updated.getId());
  }

  /**
   * Test to response.
   */
  @Test
  void testToResponse() {
    final CarEntity entity = new CarEntity();
    entity.setId("abc-123");
    entity.setMake("Tesla");
    entity.setModel("Model S");
    entity.setVersion("Plaid");
    entity.setNumberOfDoors("4");
    entity.setHp("1020");
    entity.setGrossPrice("120000");
    entity.setNettPrice("100000");

    final CarResponse response = mapper.toResponse(entity);

    assertEquals(entity.getId(), response.getId());
    assertEquals(entity.getMake(), response.getMake());
    assertEquals(entity.getModel(), response.getModel());
    assertEquals(entity.getVersion(), response.getVersion());
    assertEquals(entity.getNumberOfDoors(), response.getNumberOfDoors());
    assertEquals(entity.getHp(), response.getHp());
    assertEquals(entity.getGrossPrice(), response.getGrossPrice());
    assertEquals(entity.getNettPrice(), response.getNettPrice());
  }

}