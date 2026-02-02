package com.example.demo.service;

import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import java.util.UUID;

/**
 * The interface Customer service.
 */
public interface CustomerService {

  /**
   * Create customer customer dto.
   *
   * @param customer the customer
   * @return the customer dto
   */
  CustomerResponse CreateCustomer(CustomerDto customer);

  /**
   * Update customers customer dto.
   *
   * @param id       the id
   * @param customer the customer
   * @return the customer dto
   */
  CustomerDto updateCustomers(UUID id, CustomerDto customer);

  /**
   * Delete customer.
   *
   * @param id the id
   */
  void deleteCustomer(UUID id);

}
