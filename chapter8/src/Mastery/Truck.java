package Mastery;

public class Truck extends Vehicle {

	private double bedLength;
	private double bedWidth;
	
	public Truck(String make, String model, int year, double bedWidth, double bedLength) {
		super(make, model, year);
		this.bedWidth = bedWidth;
		this.bedLength = bedLength;
	}
	
	
	
	public void displayInfo() {
		super.displayInfo();
		System.out.println(", Bed Width: " + bedWidth + "cm, Bed Length: " + bedLength + "cm.");
		
	}
	
	
	
}
