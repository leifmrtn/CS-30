package ToTheTrash;

public class Vehicle extends Car {
	private String make, model;
	private int year;
	
	public Vehicle(String make, String model, int year) {
		this.make = make;
		this.model = model;
		this.year = year;
	}
		
	public String getMake() { return make; }
	public String getModel() { return model; }
	public String getYear() { return year; }
	
	
}
