package com.sai_acintyo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai_acintyo.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
	
	List<Payment> findByOrderIdOrderByCreatedAtDesc(Long orderId);
	
}
