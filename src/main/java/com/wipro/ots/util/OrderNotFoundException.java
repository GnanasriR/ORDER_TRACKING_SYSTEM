package com.wipro.ots.util;

public class OrderNotFoundException extends Exception {
	private String orderId;

	public OrderNotFoundException(String orderId) {
		this.orderId =orderId;
	}
	
	public String toString() {
		
		return "OrderNotfoundException : Order with ID " + orderId + "does not exsist. ";
	}
}
