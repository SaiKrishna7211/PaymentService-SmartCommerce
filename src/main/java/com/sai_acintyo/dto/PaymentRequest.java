package com.sai_acintyo.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PaymentRequest(
	
	@NotNull
    @Positive
    Long orderId,

    @NotNull
    @DecimalMin("0.01")
    BigDecimal amount,

    @NotBlank
    String paymentMethod
) {
	
}
