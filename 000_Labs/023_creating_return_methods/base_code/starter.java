/*
 *	Author:  Kenji Ross
 *  Date: 10/9/25
*/

import java.util.Scanner;

class starter {
	public static int pow(int num1, int num2){
		int counter = 0;
		while (counter < num2){
			num1 = num1*num1;
		}
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your base number? ");
		int number1 = sc.nextInt();
		System.out.println("What is your exponent number? ");
		int number2 = sc.nextInt();
		System.out.println(pow(number1,number2));

		
	}
}
