package com.sai_acintyo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.sai_acintyo.enums.PaymentStatus;

public record PaymentResponse(
		Long paymentId,
        Long orderId,
        BigDecimal amount,
        String paymentMethod,
        PaymentStatus status,
        String transactionReference,
        LocalDateTime createdAt) {

}
