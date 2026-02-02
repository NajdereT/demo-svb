package com.example.demo.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.demo.mapper.CustomerMapper;
import com.example.demo.model.CustomerEntity;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.impl.CustomerServiceImpl;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * The type Customer service impl test.
 */
@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

  @Mock
  private CustomerRepository customerRepository;

  @Mock
  private CustomerMapper customerMapper;

  @InjectMocks
  private CustomerServiceImpl customerService;

  private CustomerDto customerDto;
  private CustomerEntity customerEntity;
  private UUID id;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    id = UUID.randomUUID();

    customerDto = new CustomerDto();
    customerDto.setNaam("Jan Jansen");
    customerDto.setStraat("Hoofdstraat");
    customerDto.setHuisnummer("12A");
    customerDto.setZipcode("1234AB");
    customerDto.setPlace("Amsterdam");
    customerDto.setEmail("jan@test.nl");
    customerDto.setPhonenumber("06080832");

    customerEntity = new CustomerEntity();
    customerEntity.setNaam("Jan Jansen");
    customerEntity.setStraat("Hoofdstraat");
    customerEntity.setHuisnummer("12A");
    customerEntity.setZipcode("1234AB");
    customerEntity.setPlace("Amsterdam");
    customerEntity.setEmail("jan@test.nl");
    customerEntity.setPhonenumber("06080832");
  }

  /**
   * Test create customer.
   */
  @Test
  void testCreateCustomer() {
    final CustomerResponse customerResponse = new CustomerResponse();
    customerResponse.setNaam(customerDto.getNaam());

    when(customerMapper.toEntity(customerDto)).thenReturn(customerEntity);
    when(customerMapper.toResponse(customerEntity)).thenReturn(customerResponse);

    final CustomerResponse result = customerService.CreateCustomer(customerDto);

    assertEquals(customerDto.getNaam(), result.getNaam());
    verify(customerRepository, times(1)).save(customerEntity);
  }

  /**
   * Test update customers.
   */
  @Test
  void testUpdateCustomers() {
    when(customerRepository.findById(id.toString())).thenReturn(Optional.of(customerEntity));
    when(customerMapper.updateCustomerFromDto(customerDto, customerEntity)).thenReturn(
        customerEntity);

    final CustomerDto result = customerService.updateCustomers(id, customerDto);

    assertEquals(customerDto, result);
    verify(customerRepository, times(1)).save(customerEntity);
  }

  /**
   * Test delete customer.
   */
  @Test
  void testDeleteCustomer() {
    customerService.deleteCustomer(id);

    verify(customerRepository, times(1)).deleteById(id.toString());
  }
}