package com.example.demo.api;

import com.example.api.CustomerApi;
import com.example.demo.service.CustomerService;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import java.util.UUID;

/**
 * The type Customer api.
 */
@RestController
@RequiredArgsConstructor
public class CustomerApiImpl implements CustomerApi {

  private final CustomerService customerService;

  @Override
  public ResponseEntity<CustomerResponse> createCustomer(CustomerDto customer) {
    final CustomerResponse createdCustomer = customerService.CreateCustomer(customer);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
  }

  @Override
  public ResponseEntity<CustomerDto> updateCustomer(UUID id, CustomerDto customerUpdate) {
    final CustomerDto updatedCustomer = customerService.updateCustomers(id, customerUpdate);
    return ResponseEntity.ok(updatedCustomer);
  }

  @Override
  public ResponseEntity<String> deleteCustomer(UUID id) {
    customerService.deleteCustomer(id);
    return ResponseEntity.ok("Customer deleted successfully");
  }
}
