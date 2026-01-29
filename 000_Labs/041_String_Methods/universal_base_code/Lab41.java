/*
 *	Author:  Kenji Ross
 *  Date: 12/3/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class Lab41{
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle.");
		String name = sc.nextLine();
		int length = name.length();
		if (name.indexOf(" ") == -1){
			System.out.println("You didn't enter a space!");
		}
		else {
			System.out.println("Last name: "+name.substring(name.indexOf(" "), length));
		}
	}
}
