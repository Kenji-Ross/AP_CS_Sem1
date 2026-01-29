/*
 *	Author: Kenji Ross 
 *  Date: 10/3/25
*/

import java.util.Scanner;

class Lab20 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter your name: ");
		String name = sc.nextLine();
		System.out.print("Please enter an integer: ");
		int int1 = sc.nextInt();
		int counter = 0;
		while (counter!=int1){
			System.out.println(counter+". "+name);
			counter++;
		}

		
	}
}
