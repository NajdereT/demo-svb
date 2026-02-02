package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.demo.service.impl.LeaseRateServiceImpl;
import com.example.model.LeaserateRequest;
import com.example.model.LeaserateResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The type Lease rate service impl test.
 */
class LeaseRateServiceImplTest {

  private LeaseRateServiceImpl leaseRateService;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    leaseRateService = new LeaseRateServiceImpl();
  }

  /**
   * Test calculate lease rate.
   */
  @Test
  void testCalculateLeaseRate() {
    LeaserateRequest request = new LeaserateRequest();
    request.setMileage(45000.0);
    request.setDuration(60);
    request.setInterestRate(4.5);
    request.setNettPrice(63000.0);

    LeaserateResponse response = leaseRateService.calculateLeaseRate(request);

    assertEquals(239.82, response.getMonthlyLeaserate());
  }
}
