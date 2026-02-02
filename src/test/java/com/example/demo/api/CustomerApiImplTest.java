package com.example.demo.api;

import com.example.demo.service.CustomerService;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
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
 * The type Customer api impl test.
 */
@ExtendWith(MockitoExtension.class)
public class CustomerApiImplTest {

  @Mock
  private CustomerService customerService;

  @InjectMocks
  private CustomerApiImpl customerApi;

  private CustomerDto customerDto;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    customerDto = new CustomerDto();
    customerDto.setNaam("Jan Jansen");
    customerDto.setStraat("Hoofdstraat");
    customerDto.setHuisnummer("12A");
    customerDto.setZipcode("1234AB");
    customerDto.setPlace("Amsterdam");
    customerDto.setEmail("jan@test.nl");
    customerDto.setPhonenumber("06080832");
  }

  /**
   * Test create customer.
   */
  @Test
  void testCreateCustomer() {
    final CustomerResponse customerResponse = new CustomerResponse();
    customerResponse.setNaam(customerDto.getNaam());
    when(customerService.CreateCustomer(customerDto)).thenReturn(customerResponse);

    final ResponseEntity<CustomerResponse> response = customerApi.createCustomer(customerDto);

    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    assertEquals(customerDto.getNaam(), response.getBody().getNaam());
    verify(customerService, times(1)).CreateCustomer(customerDto);
  }

  /**
   * Test update customer.
   */
  @Test
  void testUpdateCustomer() {
    final UUID id = UUID.randomUUID();
    when(customerService.updateCustomers(id, customerDto)).thenReturn(customerDto);

    final ResponseEntity<CustomerDto> response = customerApi.updateCustomer(id, customerDto);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(customerDto, response.getBody());
    verify(customerService, times(1)).updateCustomers(id, customerDto);
  }

  /**
   * Test delete customer.
   */
  @Test
  void testDeleteCustomer() {
    final UUID id = UUID.randomUUID();

    final ResponseEntity<String> response = customerApi.deleteCustomer(id);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals("Customer deleted successfully", response.getBody());
    verify(customerService, times(1)).deleteCustomer(id);
  }
}

