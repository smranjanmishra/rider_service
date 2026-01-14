package com.zeta.rider_service.dto;

import com.zeta.rider_service.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessPaymentRequest {
    private Long rideId;
    private PaymentMethod paymentMethod;
}
