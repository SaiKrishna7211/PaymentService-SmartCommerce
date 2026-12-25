package com.sai_acintyo.service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sai_acintyo.dto.PaymentRequest;
import com.sai_acintyo.dto.PaymentResponse;
import com.sai_acintyo.entity.Payment;
import com.sai_acintyo.enums.PaymentStatus;
import com.sai_acintyo.exception.PaymentNotFoundException;
import com.sai_acintyo.repository.PaymentRepository;

@Service
public class PaymentService {
	
	private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {

        String method = request.paymentMethod()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (!List.of("CARD", "UPI", "DECLINED").contains(method)) {
            throw new IllegalArgumentException(
                    "Supported payment methods are CARD, UPI and DECLINED");
        }

        PaymentStatus status = "DECLINED".equals(method)
                ? PaymentStatus.FAILED
                : PaymentStatus.SUCCESS;

        String reference = "TXN-" + UUID.randomUUID();

        Payment payment = new Payment(
                request.orderId(),
                request.amount(),
                method,
                status,
                reference
        );

        Payment savedPayment = paymentRepository.save(payment);

        return toResponse(savedPayment);
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(paymentId));

        return toResponse(payment);
    }

    @Transactional(readOnly = true)
    public List<PaymentResponse> getPaymentsByOrderId(Long orderId) {

        return paymentRepository.findByOrderIdOrderByCreatedAtDesc(orderId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PaymentResponse toResponse(Payment payment) {

        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getTransactionReference(),
                payment.getCreatedAt()
        );
    }
}
