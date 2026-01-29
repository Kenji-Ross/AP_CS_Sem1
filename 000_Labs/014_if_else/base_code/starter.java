/*
 *	Author:  Kenji Ross
 *  Date: 9/15/25
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int rand = (int)(Math.random()*1000)+1;
		System.out.println("pick a number from 1-1000:");
		int num1 = sc.nextInt();
		if (num1 == rand){
			System.out.println("Congrats you picked the right number!!!!");
			System.out.println("The number was "+rand);
		}
		else{
			System.out.println("Your number wasn't the random number. The number was "+rand);
		}
	}
}
