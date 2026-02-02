package com.example.demo.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.example.demo.model.CustomerEntity;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

/**
 * The type Customer mapper test.
 */
class CustomerMapperTest {

  private final CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);

  /**
   * Test to entity.
   */
  @Test
  void testToEntity() {
    final CustomerDto dto = new CustomerDto();
    dto.setNaam("Jan Jansen");
    dto.setStraat("Hoofdstraat");
    dto.setHuisnummer("12A");
    dto.setZipcode("1234AB");
    dto.setPlace("Amsterdam");
    dto.setEmail("jan@test.nl");
    dto.setPhonenumber("06080832");

    final CustomerEntity entity = mapper.toEntity(dto);

    assertEquals(dto.getNaam(), entity.getNaam());
    assertEquals(dto.getStraat(), entity.getStraat());
    assertEquals(dto.getHuisnummer(), entity.getHuisnummer());
    assertEquals(dto.getZipcode(), entity.getZipcode());
    assertEquals(dto.getPlace(), entity.getPlace());
    assertEquals(dto.getEmail(), entity.getEmail());
    assertEquals(dto.getPhonenumber(), entity.getPhonenumber());
    assertNull(entity.getId());
  }

  /**
   * Test update customer from dto.
   */
  @Test
  void testUpdateCustomerFromDto() {
    final CustomerEntity entity = new CustomerEntity();
    entity.setId("123");
    entity.setNaam("Old Name");

    final CustomerDto dto = new CustomerDto();
    dto.setNaam("New Name");

    final CustomerEntity updated = mapper.updateCustomerFromDto(dto, entity);

    assertEquals("New Name", updated.getNaam());
    assertEquals("123", updated.getId());
  }

  /**
   * Test to response.
   */
  @Test
  void testToResponse() {
    final CustomerEntity entity = new CustomerEntity();
    entity.setId("abc-123");
    entity.setNaam("Jan Jansen");
    entity.setStraat("Hoofdstraat");
    entity.setHuisnummer("12A");
    entity.setZipcode("1234AB");
    entity.setPlace("Amsterdam");
    entity.setEmail("jan@test.nl");
    entity.setPhonenumber("06080832");

    final CustomerResponse response = mapper.toResponse(entity);

    assertEquals(entity.getId(), response.getId());
    assertEquals(entity.getNaam(), response.getNaam());
    assertEquals(entity.getStraat(), response.getStraat());
    assertEquals(entity.getHuisnummer(), response.getHuisnummer());
    assertEquals(entity.getZipcode(), response.getZipcode());
    assertEquals(entity.getPlace(), response.getPlace());
    assertEquals(entity.getEmail(), response.getEmail());
    assertEquals(entity.getPhonenumber(), response.getPhonenumber());
  }
}
