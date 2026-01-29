/*
 *	Author:  Kenji Ross
 *  Date: 9/10/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your first variable: ");
		int x = sc.nextInt();
		System.out.println("Please enter your Second variable: ");
		int y = sc.nextInt();
		boolean z = x != y;
		boolean a = x == y;
		if (z){
			System.out.println("The numbers are different!!");
		}
		if (a){
			System.out.println("The numbers are the same!!");
		}
	}
}
