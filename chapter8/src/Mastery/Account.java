/*

Program: Account.java          Last Date of this Revision: December, 6, 2026

Purpose: Create PersonalAcct and BusinessAcct classes that inherit the Account class presented in Chapter 8.
A personal account requires a minimum balance of $100. If the balance falls below this amount, then
$2.00 is charged (withdrawn) to the account. A business account requires a minimum balance of $500,
otherwise the account is charged $10. Create client code 

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

public class Account {

	private String name;
	protected double balance;

	public Account(double balance) {
		this.balance = balance;
	}

	public Account(String name, double balance) {
		this.name = name;
		this.balance = balance;
	}

	public String getName() {
		return name;
	}

	public double getBalance() {
		return balance;
	}

	public void withdrawal(double amt) {
		if (amt <= balance) {
			balance -= amt;
		} else {
			System.out.println("Not enough money in account.");
		}
	}

	public void deposit(double amt) {
		if (amt > 0) {
			balance += amt;
		}
	}
}
