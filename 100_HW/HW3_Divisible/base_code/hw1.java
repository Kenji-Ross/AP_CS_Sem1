/*
 *	Author:Kenji ROss
 *  Date:9/10/25
 * 	Collaborator:none 
*/

import java.util.Scanner;

class hw1 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a integer: ");
		int x = sc.nextInt();
		System.out.println("Please enter another integer: ");
		int y = sc.nextInt();
		System.out.println();
		
		if (x%2 == 0){
			System.out.println(x+" is a even number");
		}
		if (x%2 == 1){
			System.out.println(x+" is a odd number");
		}
		
		if (y%2 == 1){
			System.out.println(y+" is a odd number");
		}
		if (y%2 == 0){
			System.out.println(y+" is a even number");
		}
		System.out.println();
		
		
		if (x%3 == 0){
			System.out.println(x+" is divisible by 3!");
		}
		if (x%3 != 0){
			System.out.println(x+" is not divisible by 3!");
		}
		if (x%4 == 0){
			System.out.println(x+" is divisible by 4!");
		}
		if (x%4 != 0){
			System.out.println(x+" is not divisible by 4!");
		}
		if (x%5 == 0){
			System.out.println(x+" is divisible by 5!");
		}
		if (x%5 != 0){
			System.out.println(x+" is not divisible by 5!");
		}
		System.out.println();
		
		if (y%3 == 0){
			System.out.println(y+" is divisible by 3!");
		}
		if (y%3 != 0){
			System.out.println(y+" is not divisible by 3!");
		}
		if (y%4 == 0){
			System.out.println(y+" is divisible by 4!");
		}
		if (y%4 != 0){
			System.out.println(y+" is not divisible by 4!");
		}
		if (y%5 == 0){
			System.out.println(y+" is divisible by 5!");
		}
		if (y%5 != 0){
			System.out.println(y+" is not divisible by 5!");
		}
	}
}
