/*
 *  Author: Kenji Ross
 *  Date: 10/3/25
 *  Collaborator(s): none
*/

import java.util.Scanner;

class HW6 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int money = 100;
		int rand1;
		int rand2;
		int rand3;
		int wager;
		System.out.println("Slot Machine Rules: ");
		System.out.println("1. Each player starts with $100.");
		System.out.println("2. Input a wager less than or equal to your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
		System.out.println("   a. If two numbers match, you double your money.");
		System.out.println("   b. If three numbers match, you triple your money.");
		System.out.println("   c. If none match, you lose your money.");
		System.out.println("--------------------------------------------------");
		System.out.println();
				
		while (money > 0) {
			System.out.println("Would you like to play the slots? (Yes/yes/Y/y) or (No/no/N/n) : ");
			String choice = sc.nextLine();
			if (choice.equals("Yes") || choice.equals("yes") || choice.equals("Y") || choice.equals("y")) {
				System.out.println("You have $" + money + ". How much would you like to wager? ");
				wager = sc.nextInt();
				sc.nextLine();
				
				if (wager <= 0 || wager > money) {
					System.out.println("Invalid wager amount. Please enter a value between 1 and " +money+ ".");
				} 
				else if (money >= wager && wager>=0){
					rand1 = (int)(Math.random() * 10) + 1;
					rand2 = (int)(Math.random() * 10) + 1;
					rand3 = (int)(Math.random() * 10) + 1;
					System.out.println("Great! Let's play!!!");
					System.out.println("Your rolls are: ");
					System.out.println("_______________________");
					System.out.println(" | " + rand1 + " | " + rand2 + " | " + rand3+" | ");
					System.out.println("_______________________");
					if (rand1 == rand2 && rand2 == rand3) {
						System.out.println("JACKPOT! You're wager has now been tripled!");
						money =(money-wager) + (wager*3);
					}
					else if (rand1 == rand2 || rand1 == rand3 || rand2 == rand3) {
						System.out.println("You won! You're wager has now been doubled!");
						money = (money-wager) + (wager*2);
					}
					else {
						System.out.println("Didn't win this time, better luck next time!");
						money = money- wager;
					}

					System.out.println("You now have $" + money);
					System.out.println();
					System.out.println("--------------------------------------------------");
					System.out.println();
				}
			} 
			else if (choice.equals("No") || choice.equals("no") || choice.equals("N") || choice.equals("n")) {
				System.out.println("Sad to see you go! You still have $" + money + " left. Come again soon! Thanks!");
				break;
			} 
			else {
				System.out.println("Invalid input. Please enter Yes or No.");
			}
		}

		if (money <= 0) {
			System.out.println("You've run out of money! Thanks for coming! Come back soon!");
		}
	}
}