package com.example.demo.service.impl;

import com.example.demo.service.LeaseRateService;
import com.example.model.LeaserateRequest;
import com.example.model.LeaserateResponse;
import org.springframework.stereotype.Service;

/**
 * The type Lease rate service.
 */
@Service
public class LeaseRateServiceImpl implements LeaseRateService {

  private double calculateMonthlyLeaserate(double mileage, int duration, double interestRate,
      double nettPrice) {
    final double depreciationComponent = ((mileage / 12) * duration) / nettPrice;
    final double interestComponent = ((interestRate / 100) * nettPrice) / 12;
    final double leaserate = depreciationComponent + interestComponent;

    return Math.round(leaserate * 100.0) / 100.0;
  }

  @Override
  public LeaserateResponse calculateLeaseRate(LeaserateRequest leaserateRequest) {
    final double leaseRate = calculateMonthlyLeaserate(
        leaserateRequest.getMileage(),
        leaserateRequest.getDuration(),
        leaserateRequest.getInterestRate(),
        leaserateRequest.getNettPrice()
    );
    return new LeaserateResponse().monthlyLeaserate(leaseRate);
  }
}
