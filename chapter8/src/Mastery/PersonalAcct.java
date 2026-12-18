/*

Program: PersonalAcct.java          Last Date of this Revision: December, 6, 2026

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class PersonalAcct extends Account {

	private final int MIN_BAL = 100;
	private final int FEE = 2;

	public PersonalAcct(double balance) {
		super(balance);
	}

	public void withdrawal(double amt) {
		if (amt <= balance) {
			super.withdrawal(amt);
			if (balance < MIN_BAL) {
				System.out.println("Balance fell below $" + MIN_BAL + ". A $" + FEE + " fee has been charged.");
				super.withdrawal(FEE);
			}
		} else {
			System.out.println("Not enough money in account.");
		}
	}
}
