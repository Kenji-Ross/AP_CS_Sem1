/*
 *	Author:  Kenji ROss
 *  Date: 9/15/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your first number :");
		int first = sc.nextInt();
		System.out.println("Please enter your second number :");
		int second = sc.nextInt();
		System.out.println("Please enter your third number :");
		int third = sc.nextInt();
		System.out.println();
		
		if ((first > second)&&(first>third)){
			System.out.println("The first number is the largest");
			System.out.println("The number was "+first);
		}
		
		else if ((second > first)&&(second>third)){
			System.out.println("The second number is the largest");
			System.out.println("The number was "+second);
		}
		
		else if ((third > first)&&(third>second)){
			System.out.println("The third number is the largest");
			System.out.println("The number was "+third);
		}
		
		if ((first < second)&&(first<third)){
			System.out.println("The first number is the smallest");
			System.out.println("The number was "+first);
		}
		
		else if ((second < first)&&(second<third)){
			System.out.println("The second number is the smallest");
			System.out.println("The number was "+second);
		}
		
		else if ((third < first)&&(third<second)){
			System.out.println("The third number is the smallest");
			System.out.println("The number was "+third);
		}
	}
}
