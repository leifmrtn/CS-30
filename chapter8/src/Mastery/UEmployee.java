/*

Program: UEmployee.java          Last Date of this Revision: December, 6, 2026

Purpose: Create a UEmployee class that contains member variables for the university employee name and salary.
The UEmployee class should contain member methods for returning the employee name and salary.
Create Faculty and Staff classes that inherit the UEmployee class. The Faculty class should include
members for storing and returning the department name. The Staff class should include members for
storing and returning the job title.

Author: Leif Martin
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class UEmployee {
	private String name;
	private double salary;
	
	public UEmployee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public String getName() { return name; }
	
	public double getSalary() { return salary; }
}



