package Mastery;

public class Minivan extends Vehicle {

	private int numSeats;
	
	public Minivan(String make, String model, int year, int numSeats) {
		super(make, model, year);
		this.numSeats = numSeats;
		
	}
	
	public void displayInfo() {
		super.displayInfo();
		System.out.println(", Number of Seats: " + numSeats + ".");
		
	}
	
	
	
	
}
