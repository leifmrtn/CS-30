/*
 * 
 *Create PersonalAcct and BusinessAcct classes that inherit the Account class presented in Chapter 8.
A personal account requires a minimum balance of $100. If the balance falls below this amount, then
$2.00 is charged (withdrawn) to the account. A business account requires a minimum balance of $500,
otherwise the account is charged $10. Create client code 
 * 
 * 
 * 
 * 
 * 
 */

/*

Program: Account.java          Last Date of this Revision: December, 6, 2026

Purpose: ????

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package ToTheTrash;

import java.text.NumberFormat;

public class Account {
		private double balance;
		private Customer cust;
		private String acctID;
		
		
		public Account(double bal, String Name) {
			balance = bal;
			cust = new Customer(Name);
		}

		public Account(String ID) {
			balance = 0;
			cust = new Customer("", "");
			acctID = ID;
		}

		public String getID() {
		 	return(acctID);
		}

		public double getBalance() {
		 	return(balance);
		}
		public void deposit(double amt) {
		 	balance += amt;
		}

		public void withdrawel(double amt) {
		 	if (amt <= balance) {
		 		balance -= amt;
		 	} else {
		 		System.out.println("Not enough money in account.");
		 	}
		}

		public boolean equals(Object acct) {
			Account testAcct = (Account)acct;
			if (acctID.equals(testAcct.acctID)) {
					return(true);
				} else {
					return(false);
				}
		}

		public String toString() {
			String accountString;
			NumberFormat money = NumberFormat.getCurrencyInstance();

			accountString = acctID + "\n";
			accountString += cust.toString();
			accountString += "Current balance is " + money.format(balance);
		 	return(accountString);
		}
	}
