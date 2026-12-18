/*

Program: Vehicle.java          Last Date of this Revision: December, 8, 2026

Purpose: Create a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Create Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented. 

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class Vehicle {

	private String make, model;
	private int year;
	
	public Vehicle(String make, String model, int year) {
		this.make = make;
		this.model = model;
		this.year = year;
	}
	
	public void displayInfo() {
		System.out.print(year + ", " + make + ", " + model);
	}
	
	


}
