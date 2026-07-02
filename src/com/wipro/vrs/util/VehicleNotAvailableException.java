package com.wipro.vrs.util;

public class VehicleNotAvailableException extends Exception {
public VehicleNotAvailableException(String message) {
	super(message);
}
public String toString() {
	return getMessage();
}
}
