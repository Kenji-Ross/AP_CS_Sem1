/*
 *	Author:  Kenji Ross
 *  Date: 9/3/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an x value:");
		double x = sc.nextDouble();
		System.out.println("Enter a y value:");
		double y = sc.nextDouble();
		System.out.println("Max = "+Math.max(x,y));
		System.out.println("Square root = "+Math.sqrt(y));
		System.out.println("Power = "+Math.pow(x,y));
		
		
		
	}
}
