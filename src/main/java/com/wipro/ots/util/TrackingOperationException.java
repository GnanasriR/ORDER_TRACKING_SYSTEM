package com.wipro.ots.util;

public class TrackingOperationException extends Exception{
	  private String message;

	    public TrackingOperationException(String message) {
	        this.message = message;
	    }

	    @Override
	    public String toString() {
	        return "TrackingOperationException: " + message;
	    }

 }
 
 
 

