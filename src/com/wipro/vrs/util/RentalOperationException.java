package com.wipro.vrs.util;

public class RentalOperationException extends Exception {
public RentalOperationException (String message) {
	super(message);
}
public String toString() {
	return getMessage();
}
}
