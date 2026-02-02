package com.example.demo.api;

import com.example.demo.service.LeaseRateService;
import com.example.model.LeaserateRequest;
import com.example.model.LeaserateResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

/**
 * The type Lease rate api impl test.
 */
@ExtendWith(MockitoExtension.class)
public class LeaseRateApiImplTest {

  @Mock
  private LeaseRateService leaseRateService;

  @InjectMocks
  private LeaseRateApiImpl leaseACarApi;

  private LeaserateRequest request;
  private LeaserateResponse response;

  /**
   * Sets up.
   */
  @BeforeEach
  void setUp() {
    request = new LeaserateRequest();
    request.setMileage(45000.0);
    request.setDuration(60);
    request.setInterestRate(4.5);
    request.setNettPrice(63000.0);

    response = new LeaserateResponse();
    response.setMonthlyLeaserate(239.76);
  }

  /**
   * Test calculate monthly leaserate.
   */
  @Test
  void testCalculateMonthlyLeaserate() {
    when(leaseRateService.calculateLeaseRate(request)).thenReturn(response);

    ResponseEntity<LeaserateResponse> actualResponse = leaseACarApi.calculateMonthlyLeaserate(
        request);

    assertEquals(239.76, actualResponse.getBody().getMonthlyLeaserate());
    verify(leaseRateService, times(1)).calculateLeaseRate(request);
  }
}
