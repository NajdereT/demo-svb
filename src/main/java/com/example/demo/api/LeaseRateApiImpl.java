package com.example.demo.api;

import com.example.api.LeaserateApi;
import com.example.demo.service.LeaseRateService;
import com.example.model.LeaserateRequest;
import com.example.model.LeaserateResponse;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * The type Lease rate api.
 */
@RestController
@RequiredArgsConstructor
public class LeaseRateApiImpl implements LeaserateApi {

  private final LeaseRateService leaseRateService;

  @Override
  @RolesAllowed("USER")

  public ResponseEntity<LeaserateResponse> calculateMonthlyLeaserate(
      LeaserateRequest leaserateRequest) {
    LeaserateResponse response = leaseRateService.calculateLeaseRate(leaserateRequest);
    return ResponseEntity.ok(response);
  }
}