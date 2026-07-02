package com.wipro.vrs.service;
import com.wipro.vrs.util.*;
import com.wipro.vrs.entity.*;

import java.time.LocalDate;
import java.util.ArrayList;
public class VehicleRentalService {
private ArrayList <Vehicle> vehicles;
private ArrayList <Customer> customers;
private ArrayList <Rental> rentals;

public VehicleRentalService(ArrayList<Vehicle>vehicles,ArrayList<Customer>customers,ArrayList<Rental>rentals) {
	this.vehicles=vehicles;
	this.customers=customers;
	this.rentals=rentals;
}
public boolean validateCustomer(String customerId) throws InvalidCustomerException{
	if(customerId==null||customerId.isEmpty()) {
		throw new InvalidCustomerException("Customer is null or empty");
	}
	for(Customer c:customers) {
		if(c.getCustomerId().equals(customerId)) {
		return true;	
		}
	}
	throw new InvalidCustomerException("Customer ID doesn't exist");
}
public boolean checkVehicleAvailability(String vehicleId) throws VehicleNotAvailableException{
	for(Vehicle v:vehicles) {
		if(v.getVehicleId().equals(vehicleId)&& v.isAvailable()) {
			return true;
		}
	}
	throw new VehicleNotAvailableException("Vehicle is not available");
}
public Rental startRental(String customerId,String vehicleId,int days)
	throws InvalidCustomerException,VehicleNotAvailableException,RentalOperationException{
	validateCustomer(customerId);
	checkVehicleAvailability(vehicleId);
	if(days<=0) {
		throw new RentalOperationException("Rental days must be greater than 0");
	}
	Customer customer=null;
	for(Customer c:customers) {
		if(c.getCustomerId().equals(customerId)) {
			customer=c;
			break;
		}
	}
	Vehicle vehicle=null;
	for(Vehicle v:vehicles) {
		if(v.getVehicleId().equals(vehicleId)) {
			vehicle=v;
			break;
		}
	}
	
	String rentalId="R"+String.format("%03d",rentals.size()+1);
	LocalDate startDate=LocalDate.now();
	LocalDate expectedEndDate=startDate.plusDays(days);
	Rental rental=new Rental(rentalId,customerId,vehicleId,startDate,expectedEndDate,null,0.0,false);
	vehicle.setAvailable(false);
	customer.setActiveRentals(customer.getActiveRentals()+1);
	rentals.add(rental);
	return rental;
}

public double endRental(String rentalId,java.time.LocalDate actualEndDate)throws RentalOperationException {
	Rental rental=null;
	for(Rental r:rentals) {
		if(r.getRentalId().equals(rentalId)) {
			rental=r;
			break;
		}
	}
	if(rental==null) {
		throw new RentalOperationException("Rental not found"); 
	}
	if(rental.isClosed()) {
		throw new RentalOperationException("Rental already closed"); 
	}
	rental.setActualEndDate(actualEndDate);
	rental.setClosed(true);
Vehicle vehicle=null;
for(Vehicle v:vehicles) {
	if(v.getVehicleId().equals(rental.getVehicleId())) {
		vehicle=v;
		vehicle.setAvailable(true);
		break;
	}
}
Customer customer=null;
for(Customer c:customers) {
	if(c.getCustomerId().equals(rental.getCustomerId())) {
		customer=c;
		customer.setActiveRentals(customer.getActiveRentals()-1);
		break;
	}
}
double charge = calculateCharge(
        rental,
        customer.getCustomerType(),
        vehicle.getBaseDailyRate());

rental.setTotalCharge(charge);

return charge;
}
private double calculateCharge(Rental rental, String customerType, double baseDailyRate) {

    long days = java.time.temporal.ChronoUnit.DAYS.between(
            rental.getStartDate(),
            rental.getActualEndDate());

    if (days == 0) {
        days = 1;
    }

    double totalCharge = days * baseDailyRate;

    if (rental.getActualEndDate().isAfter(rental.getExpectedEndDate())) {

        long lateDays = java.time.temporal.ChronoUnit.DAYS.between(
                rental.getExpectedEndDate(),
                rental.getActualEndDate());

        totalCharge += lateDays * 500;   
    }

    if (customerType.equalsIgnoreCase("CORPORATE")) {
        totalCharge = totalCharge * 0.90;   
    }

    return totalCharge;
}
}
