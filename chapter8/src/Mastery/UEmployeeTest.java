/*

Program: UEmployeeTest.java          Last Date of this Revision: December, 6, 2026

Purpose: Test The UEmployee class

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class UEmployeeTest {

	public static void main(String[] args) {
		Faculty teacher = new Faculty("John Smith", 75000.00, "English");
		Staff manager = new Staff("Jennifer White", 150000.00, "Student Coordinator");
		
		System.out.println("Faculty: " + teacher.getName() + ", Department: " + teacher.getDepartment() + ", Salary: $" + String.format("%.2f",teacher.getSalary()) + ".");
		System.out.println("Staff: " + manager.getName() + ", Title: " + manager.getTitle() + ", Salary: $" + String.format("%.2f",manager.getSalary()) + ".");


	}

}

/*	Screen Dump

Faculty: John Smith, Department: English, Salary: $75000.00.
Staff: Jennifer White, Title: Student Coordinator, Salary: $150000.00.

*/