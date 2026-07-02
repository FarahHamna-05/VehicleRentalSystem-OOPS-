package com.wipro.vrs.util;

public class InvalidCustomerException extends Exception {
public InvalidCustomerException (String message) {
	super(message);
}
public String toString() {
	return getMessage();
}
}
