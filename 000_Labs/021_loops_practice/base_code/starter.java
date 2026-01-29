/*
 *	Author:  kenji ross
 *  Date: 10/9/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int number = (int)(Math.random()*(1000)+1);
		int guess = 0;
		while (guess != number){
			System.out.print("Please enter a number between 1 and 1000:");
			guess = sc.nextInt();
			if (guess > number){
				System.out.println("Your number was too high, guess again.");
			}
			else if (guess<number){
				System.out.println("Your number was too low, guess again.");
			}
			else if (guess == number){
				System.out.println("You got the number!!! Congrats!");
			}
		}
		
		
		
	}
}
