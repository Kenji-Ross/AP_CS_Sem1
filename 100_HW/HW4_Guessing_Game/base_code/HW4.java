/*
 *	Author:Kenji Ross
 *  Date:9/17/25
 * 	Collaborator:none
*/

import java.util.Scanner;

class HW4 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int question = (int)(Math.random()*3+1);
		System.out.println("The goal of the game is to guess a word with two hints!");
		System.out.println();

		if (question == 1){
			System.out.println("It is a name");
			String name = sc.nextLine();
			System.out.println();
			if ((name).equals("Kenji")||(name).equals("kenji")){
				System.out.println("You got it! Woo!");
			}
			else{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("It is my name");
				name = sc.nextLine();
				System.out.println();
				if ((name).equals("Kenji")||(name).equals("kenji")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("The answer was Kenji, better luck next time!");
				}
			} 
		}
		
		
		else if (question == 2) {
			System.out.println("I’m spotted, silent, and see the world from above the trees.");
			String answer1 = sc.nextLine();
			System.out.println();
			if ((answer1).equals("Giraffe")||(answer1).equals("giraffe")){
				System.out.println("You got it! Woo!");
			}
			else{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("My legs are longer than most animals’ entire bodies.");
				answer1 = sc.nextLine();
				System.out.println();
				if ((answer1).equals("Giraffe")||(answer1).equals("giraffe")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("The answer was Giraffe, better luck next time!");
				}
			} 
		} 
		
		
		else if (question == 3){
			System.out.println("I am always with you, yet vanish in darkness.");
			String answer2 = sc.nextLine();
			System.out.println();
			if ((answer2).equals("Shadow")||(answer2).equals("shadow")){
				System.out.println("You got it! Woo!");
			}
			else{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("You cannot touch me, but I mimic your every move.");
				answer2 = sc.nextLine();
				System.out.println();
				if ((answer2).equals("Shadow")||(answer2).equals("shadow")){
					System.out.println("You got it! Woo!");
				}
				else{
					System.out.println("The answer was Shadow, better luck next time!");
				}
			} 
		}
	}
}
