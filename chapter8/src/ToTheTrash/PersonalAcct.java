/*

Program: PersonalAcct.java          Last Date of this Revision: December, 6, 2026

Purpose: ???

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package ToTheTrash;

public class PersonalAcct extends Account {

	private static final double MIN_BAL = 100.00;
	private static final double FEE = 2.00;
	
	public PersonalAcct(double balance, String Name) {
		super(balance, Name);
	}
	
	public void withdrawel(double amt) {
		super.withdrawel(amt);
		if(getBalance() < MIN_BAL) {
			System.out.println("You have dropped below $100.00, and have been charged $2.00.");
			super.withdrawel(FEE);
		}
	}
	
}
