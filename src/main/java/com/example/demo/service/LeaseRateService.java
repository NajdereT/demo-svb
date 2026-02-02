package com.example.demo.service;

import com.example.model.LeaserateRequest;
import com.example.model.LeaserateResponse;

/**
 * The interface Lease rate service.
 */
public interface LeaseRateService {

  /**
   * Calculate lease rate leaserate response.
   *
   * @param leaserateRequest the leaserate request
   * @return the leaserate response
   */
  LeaserateResponse calculateLeaseRate(LeaserateRequest leaserateRequest);
}
