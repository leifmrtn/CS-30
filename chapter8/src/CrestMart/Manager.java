package CrestMart;

public class Manager extends Employee {
	private double yearlySalary;
	
	//Contructor Method
	public Manager(String fN, String lN, double S) {
		super(fN, lN);
		yearlySalary = S;
	}
	
	public double pay(double weeks) {
		double payEarned;
		
		payEarned = yearlySalary/52 * weeks;
		
		return payEarned;
	}
	
	
	public String toString() {
		return(super.toString()
				+ ", Manager"
				+ "Salary: "
				+ yearlySalary);	
	}
}
