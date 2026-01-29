/*
 *	Author:  Kenji Ross
 *  Date: 1/13/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a character: ");
		String character = sc.nextLine();
		System.out.println("Enter a height:");
		int height = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter a width:");
		int width = sc.nextInt();
		sc.nextLine();
		
		for (int x = 0; x < height; x++){
			for (int y = 0; y<width; y++){
				System.out.print(character);
			}
			System.out.println();
		}
		
		
	}
}
