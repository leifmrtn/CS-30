/*

Program: Faculty.java          Last Date of this Revision: December, 6, 2026

Purpose: The Faculty class should include members for storing and returning the department name. 

Author: Leif Martin
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class Faculty extends UEmployee {
	
	private String department;
	
	public Faculty(String name, double salary, String department) {
		super(name, salary);
		this.department = department;
	}
	
	public String getDepartment() { return department; }
	public void setDepartment(String department) { this.department = department; }
	
}
