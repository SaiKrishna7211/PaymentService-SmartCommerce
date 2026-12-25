package com.sai_acintyo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.sai_acintyo.dto.ApiResponse;
import com.sai_acintyo.dto.PaymentRequest;
import com.sai_acintyo.dto.PaymentResponse;
import com.sai_acintyo.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
	
	 private final PaymentService paymentService;

	    public PaymentController(PaymentService paymentService) {
	        this.paymentService = paymentService;
	    }

	    @PostMapping("/process")
	    @ResponseStatus(HttpStatus.CREATED)
	    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(
	            @Valid @RequestBody PaymentRequest request) {
	    	
	    	PaymentResponse response = paymentService.processPayment(request);
	    	
	        return ResponseEntity.status(HttpStatus.CREATED)
	        		.body(ApiResponse.success(HttpStatus.CREATED.value(), "Payment Processing Completed", response));
	    }

	    @GetMapping("/{paymentId}")
	    public ResponseEntity<ApiResponse<PaymentResponse>> getPayment(@PathVariable Long paymentId) {
	    	
	    	PaymentResponse response = paymentService.getPayment(paymentId);
	    	
	        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Payment fetched successfully", response));
	    }

	    @GetMapping("/order/{orderId}")
	    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getPaymentsByOrderId(
	            @PathVariable Long orderId) {
	    	
	    	List<PaymentResponse> response = paymentService.getPaymentsByOrderId(orderId);
	    	
	        return ResponseEntity.ok(ApiResponse.success(
	        		HttpStatus.OK.value(), "All Payments related to order : "+orderId+" are fetched successfully", response));
	    }
}
