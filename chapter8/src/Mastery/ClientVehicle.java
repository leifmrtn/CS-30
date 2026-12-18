/*

Program: ClientVehicle.java          Last Date of this Revision: December, 8, 2026

Purpose: Test Vehicle.java

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class ClientVehicle {

	public static void main(String[] args) {
		Car car = new Car("Toyota", "Corolla", 2013, 195);
		Truck truck = new Truck("Ford", "Maverick", 2022, 138.2, 182.9);
		Minivan minivan = new Minivan("Honda", "Odyssey", 2017, 7);
	
		car.displayInfo();
		truck.displayInfo();
		minivan.displayInfo();

	}	
	
}

/* Screen Dump
2013, Toyota, Corolla, Top speed: 195km/h.
2022, Ford, Maverick, Bed Width: 138.2cm, Bed Length: 182.9cm.
2017, Honda, Odyssey, Number of Seats: 7.
 
 */ 
