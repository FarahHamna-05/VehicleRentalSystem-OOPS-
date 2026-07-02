package com.wipro.vrs.entity;

import java.time.LocalDate;

public class Rental {
private String rentalId;
private String customerId;
private String vehicleId;
private java.time.LocalDate startDate;
private java.time.LocalDate expectedEndDate;
private java.time.LocalDate actualEndDate;
private double totalCharge;
private boolean closed;

public Rental(String rentalId, String customerId, String vehicleId, LocalDate startDate, LocalDate expectedEndDate,
		LocalDate actualEndDate, double totalCharge, boolean closed) {
	
	this.rentalId = rentalId;
	this.customerId = customerId;
	this.vehicleId = vehicleId;
	this.startDate = startDate;
	this.expectedEndDate = expectedEndDate;
	this.actualEndDate = actualEndDate;
	this.totalCharge = totalCharge;
	this.closed = closed;
}
public String getRentalId() {
	return rentalId;
}
public void setRentalId(String rentalId) {
	this.rentalId = rentalId;
}
public String getCustomerId() {
	return customerId;
}
public void setCustomerId(String customerId) {
	this.customerId = customerId;
}
public String getVehicleId() {
	return vehicleId;
}
public void setVehicleId(String vehicleId) {
	this.vehicleId = vehicleId;
}
public java.time.LocalDate getStartDate() {
	return startDate;
}
public void setStartDate(java.time.LocalDate startDate) {
	this.startDate = startDate;
}
public java.time.LocalDate getExpectedEndDate() {
	return expectedEndDate;
}
public void setExpectedEndDate(java.time.LocalDate expectedEndDate) {
	this.expectedEndDate = expectedEndDate;
}
public java.time.LocalDate getActualEndDate() {
	return actualEndDate;
}
public void setActualEndDate(java.time.LocalDate actualEndDate) {
	this.actualEndDate = actualEndDate;
}
public double getTotalCharge() {
	return totalCharge;
}
public void setTotalCharge(double totalCharge) {
	this.totalCharge = totalCharge;
}
public boolean isClosed() {
	return closed;
}
public void setClosed(boolean closed) {
	this.closed = closed;
}

}
