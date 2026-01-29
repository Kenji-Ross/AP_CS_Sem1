/*
 *	Author:  Kenji Ross
 *  Date: 10/22/25
*/

import pkg.*;
import java.util.*;
class Lab27 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to the Kenji's ATM!");
		System.out.println("We're going to create a bank account! What info do we know?");
		System.out.println("1 - Nothing");
		System.out.println("2 - Owner");
		System.out.println("3 - Owner and Initial Deposit");
		int choice1 = sc.nextInt();
		sc.nextLine();
		if (choice1 == 2){
			System.out.println("What is the name of the owner of this bank account?");
			String owner = sc.nextLine();
			BankAccount x = new BankAccount(owner);
			x.displayAccountInfo();
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			String input2 = sc.nextLine();
			if (input2.equals("yes")||(input2.equals("Yes"))){
				x.checkBalance();
			}
			else {
				System.out.println("Great! No balance checked.");
			}
		}
		else if (choice1 == 3){
			System.out.println("What is the name of the owner of this bank account?");
			String owner = sc.nextLine();
			System.out.println("How much are you initally depositing into this account?");
			int deposit = sc.nextInt();
			sc.nextLine();
			BankAccount x = new BankAccount(owner, deposit);
			x.displayAccountInfo();
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			String input2 = sc.nextLine();
			if (input2.equals("yes")||(input2.equals("Yes"))){
				x.checkBalance();
			}
			else {
			System.out.println("Great! No balance checked.");
		}
		}
		else {
			System.out.println();
			System.out.println("Account successfully created!");
			BankAccount x = new BankAccount();
			x.displayAccountInfo();
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			String input2 = sc.nextLine();
			if (input2.equals("yes")||(input2.equals("Yes"))){
				x.checkBalance();
			}
			else {
				System.out.println("Great! No balance checked.");
			}
		}
		System.out.println("Thank you for coming to the Kenji's ATM!");
		
	}
}