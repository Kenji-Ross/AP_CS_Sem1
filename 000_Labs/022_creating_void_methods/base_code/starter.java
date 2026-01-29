/*
 *	Author:  Kenji Ross
 *  Date: 10/9/25
*/

import java.util.Scanner;

class starter {
	public static void toString(String x){
		System.out.println("This is using the methods!");
		System.out.println(x);
	}
	
	public static void toStringCombined(String x, String y){
		System.out.println(x+" "+y);
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Write a sentence!");
		String firstscentence = sc.nextLine();
		System.out.println("Write a sentence!");
		String secondscentence = sc.nextLine();
		System.out.println();
		toString(firstscentence);
		toStringCombined(firstscentence, secondscentence);
		
		
	}
}
