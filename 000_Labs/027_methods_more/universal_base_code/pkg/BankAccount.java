/*
 *	Author:  Kenji Ross
 *  Date: 10/24/25
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	private String Owner;
	private int AccountNumber = 50;
	private double Balance;
	private boolean isActive;
	private static int nextAccountNumber = (int)(Math.random()*(950)+50);

	// -------CONSTRUCTORS-------
	public BankAccount(){
		Owner = "Unknown";
		AccountNumber = nextAccountNumber;
		nextAccountNumber++;
		Balance = 0;
		isActive = true;
	}
	public BankAccount(String o, double b){
		Owner = o;
		AccountNumber = nextAccountNumber;
		nextAccountNumber++;
		Balance = b;
		isActive = true;
	}
	public BankAccount(String o){
		Owner = o;
		AccountNumber = nextAccountNumber;
		nextAccountNumber++;
		Balance = 0;
		isActive = true;
	}

	// -------METHODS-------
	public void displayAccountInfo(){
		System.out.println("---------------------");
		System.out.println("Owner: "+Owner);
		System.out.println("Account Number: "+AccountNumber);
		System.out.println("Balance: "+Balance);
		System.out.println("Active? : "+isActive);
	}
	public void checkBalance(){
		System.out.println("Balance: "+Balance);
	}
	
}