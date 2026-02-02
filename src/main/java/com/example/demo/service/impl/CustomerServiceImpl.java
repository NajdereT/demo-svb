package com.example.demo.service.impl;

import com.example.demo.mapper.CustomerMapper;
import com.example.demo.model.CustomerEntity;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;
import com.example.model.CustomerDto;
import com.example.model.CustomerResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.UUID;

/**
 * The type Customer service.
 */
@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

  private final CustomerMapper customerMapper;
  private final CustomerRepository customerRepository;


  /**
   * Instantiates a new Customer service.
   *
   * @param customerMapper     the customer mapper
   * @param customerRepository the customer repository
   */
  public CustomerServiceImpl(CustomerMapper customerMapper, CustomerRepository customerRepository) {
    this.customerMapper = customerMapper;
    this.customerRepository = customerRepository;
  }

  @Override
  public CustomerResponse CreateCustomer(CustomerDto customer) {
    final CustomerEntity customerEntity = customerMapper.toEntity(customer);

    customerRepository.save(customerEntity);
    log.atInfo().log("created customer successfully");
    return customerMapper.toResponse(customerEntity);
  }

  @Override
  public CustomerDto updateCustomers(UUID id, CustomerDto customer) {
    final CustomerEntity customerCurrent = customerRepository.findById(id.toString())
        .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    customerRepository.save(customerMapper.updateCustomerFromDto(customer, customerCurrent));
    log.atInfo().log("Updated customer successfully");
    return customer;
  }

  @Override
  public void deleteCustomer(UUID id) {
    customerRepository.deleteById(String.valueOf(id));
    log.atInfo().log("deleted customer successfully");
  }
}
