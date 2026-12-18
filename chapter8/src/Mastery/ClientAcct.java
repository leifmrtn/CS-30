
/*

Program: ClientAcct.java          Last Date of this Revision: December, 6, 2026

Purpose: Test Account.java

Author: Leif Martin 
School: CHHS
Course: Computer Programming CSE3130
 
*/

package Mastery;

import java.util.Scanner;

public class ClientAcct {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		Account account = null;
		double amount;

		System.out.print("Would you like to create a (P)ersonal or (B)usiness account?: ");
		String acctType = in.nextLine().toLowerCase();

		System.out.print("What is your starting balance?: ");
		double startingBal = in.nextDouble();

		if (acctType.equals("p")) {
			account = new PersonalAcct(startingBal);
		} else if (acctType.equals("b")) {
			account = new BusinessAcct(startingBal);
		} else {
			System.out.println("Invalid account type.");
			in.close();
			return;
		}

		System.out.printf("Account created! Current balance: $%.2f%n", account.getBalance());
		

		while (true) {
			in.nextLine();
			System.out.print("\nWould you like to make a (W)ithdrawal, (D)eposit, or quit (else)?: ");
			String choice = in.nextLine().toLowerCase();

			switch (choice) {
			case "w":
				System.out.print("How much would you like to withdraw?: ");
				amount = in.nextDouble();
				account.withdrawal(amount);
				System.out.printf("Current balance: $%.2f%n", account.getBalance());
				break;

			case "d":
				System.out.print("How much would you like to deposit?: ");
				amount = in.nextDouble();
				account.deposit(amount);
				System.out.printf("Current balance: $%.2f%n", account.getBalance());
				break;

			default:
				System.out.printf("Final balance: $%.2f. Goodbye!%n", account.getBalance());
				in.close();
				return;
			}
		}
	}
}

/* Screen Dump
Would you like to create a (P)ersonal or (B)usiness account?: p
What is your starting balance?: 1200
Account created! Current balance: $1200.00

Would you like to make a (W)ithdrawal, (D)eposit, or quit (else)?: w
How much would you like to withdraw?: 20
Current balance: $1180.00

Would you like to make a (W)ithdrawal, (D)eposit, or quit (else)?: d
How much would you like to deposit?: 200
Current balance: $1380.00

Would you like to make a (W)ithdrawal, (D)eposit, or quit (else)?: w
How much would you like to withdraw?: 1300
Balance fell below $100. A $2 fee has been charged.
Current balance: $78.00

Would you like to make a (W)ithdrawal, (D)eposit, or quit (else)?: e
Final balance: $78.00. Goodbye!

 */
