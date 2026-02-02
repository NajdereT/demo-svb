package com.example.demo.mapper;

import com.example.demo.model.CustomerEntity;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * The interface Customer mapper.
 */
@Mapper(componentModel = "spring")
public interface CustomerMapper {

  /**
   * To entity customer entity.
   *
   * @param customerDto the customer dto
   * @return the customer entity
   */
  @Mapping(target = "id", ignore = true)
  CustomerEntity toEntity(CustomerDto customerDto);

  /**
   * Update customer from dto customer entity.
   *
   * @param dto      the dto
   * @param customer the customer
   * @return the customer entity
   */
  CustomerEntity updateCustomerFromDto(CustomerDto dto, @MappingTarget CustomerEntity customer);


  /**
   * To response customer response.
   *
   * @param carEntity the car entity
   * @return the customer response
   */
  CustomerResponse toResponse(CustomerEntity carEntity);

}
