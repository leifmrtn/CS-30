/*

Program: Staff.java          Last Date of this Revision: December, 6, 2026

Purpose: The Staff class should include members for storing and returning the job title.

Author: Leif Martin
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class Staff extends UEmployee {
	
	private String title;
	
	public Staff(String name, double salary, String title) {
		super(name, salary);
		this.title = title;
	}
	
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	
	
	
}
