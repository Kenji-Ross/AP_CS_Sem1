/*
 *	Author:  Kenji Ross
 *  Date: 10/22/25
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BankAccount x = new BankAccount();
		BankAccount y = new BankAccount("Kenji", 6767.77);
		BankAccount james = new BankAccount("James Gerald");
		BankAccount me = new BankAccount("Me!!!",99999999.99);
		BankAccount ira = new BankAccount("IRA!!! the goat", 94.45);
		x.printDetails();
		y.printDetails();
		james.printDetails();
		me.printDetails();
		ira.printDetails();
		
		
	}
}
