/*
 *	Author:Kenji Ross
 *  Date:9/16/25
 *	Collaborator(s): none
*/

import java.util.Scanner;

class exercise1 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 numbers to create a range for your random number");
		System.out.println("Please enter an integer: ");
		int num1 = sc.nextInt();
		System.out.println("Please enter another integer (bigger than the first): ");
		int num2 = sc.nextInt();
		
		
		while (num1>num2){
			System.out.println("Please enter another integer bigger than "+num1);
			num2 = sc.nextInt();
		}
		
		
		System.out.println("Your range is from "+num1+" to "+num2+".");
		System.out.println("Here are 5 numbers generated in that range.");
		
		int counter = 0;
		while (counter<5){
			System.out.print((int)(Math.random()*(num2-(num1))+num1));
			System.out.print(" ");
			counter= counter+1;
		}
		
	}
}