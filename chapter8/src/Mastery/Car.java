package Mastery;

public class Car extends Vehicle {
	
	int topSpeed;
	
	public Car(String make, String model, int year, int topSpeed) {
		super(make, model, year);
		this.topSpeed = topSpeed;
	}
	
	public void displayInfo() {
		super.displayInfo();
		System.out.println(", Top speed: " + topSpeed + "km/h.");
		
	}
	
}
