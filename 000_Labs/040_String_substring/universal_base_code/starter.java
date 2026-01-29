/*
 *	Author:  Kenji ROss
 *  Date: 12/3/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word:");
		String scentence = sc.nextLine();
		for(int i = 0; i<scentence.length(); i++){
			System.out.println(i +" "+ scentence.substring(i,i+1));
		}
		
		
	}
}
