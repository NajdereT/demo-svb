package com.example.demo.mapper;

import com.example.demo.model.CarEntity;
import com.example.model.CarDto;
import com.example.model.CarResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * The interface Car mapper.
 */
@Mapper(componentModel = "spring")
public interface CarMapper {

  /**
   * To entity car entity.
   *
   * @param dto the dto
   * @return the car entity
   */
  @Mapping(target = "id", ignore = true)
  CarEntity toEntity(CarDto dto);

  /**
   * Update car from dto car entity.
   *
   * @param dto the dto
   * @param car the car
   * @return the car entity
   */
  CarEntity updateCarFromDto(CarDto dto, @MappingTarget CarEntity car);

  /**
   * To response car response.
   *
   * @param carEntity the car entity
   * @return the car response
   */
  CarResponse toResponse(CarEntity carEntity);

}
