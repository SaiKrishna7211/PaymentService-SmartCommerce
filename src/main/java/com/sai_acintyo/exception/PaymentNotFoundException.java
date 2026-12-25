package com.sai_acintyo.exception;

public class PaymentNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PaymentNotFoundException() {
		
	}
	public PaymentNotFoundException(Long paymentId) {
        super("Payment not found with ID: " + paymentId);
    }

}
