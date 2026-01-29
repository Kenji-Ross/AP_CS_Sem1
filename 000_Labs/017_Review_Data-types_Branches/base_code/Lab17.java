/*
 *	Author:  Kenji Ross
 *  Date: 9/17/25
*/

import java.util.Scanner;
import java.util.Random;

class Lab17 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is you name?");
		String name = sc.nextLine();
		System.out.println("What is your title. Ex. King henry the great");
		String title = sc.nextLine();
		
		
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue?");
		String choice = sc.nextLine();
		if (choice.equals("Wizard")||choice.equals("wizard")){
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		else if (choice.equals("Warrior")||choice.equals("warrior")){
			System.out.println("You've chosen the Warrior! For honor!");
		}
		else if (choice.equals("Rogue")||choice.equals("rogue")){
			System.out.println("You've chosen the Rogue! How cunning!");
		}
		else {
			System.out.println("You've decided not to chose a role. Rerun program.");
		}
		
		System.out.println();
		int points = 20;
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		
		System.out.print("Strength (1-10): ");
		int strength = sc.nextInt();
		if ((strength<=10)&&(strength>0)){
			points = points - strength;
			System.out.println("You have "+points+" remaining");
		}
		else{
			while (strength>10||(strength<=0)){
			System.out.print("Please input a the correct value.\n Strength (1-10):  ");
			strength = sc.nextInt();
			}
			points = points - strength;
			System.out.println("You have "+points+" remaining");
		}
		
		
		System.out.print("dexterity (1-10): ");
		int dexterity = sc.nextInt();
		if ((dexterity<=10)&&(dexterity>0)){
			points = points - dexterity;
			System.out.println("You have "+points+" remaining");
		}
		else{
			while (dexterity>10||(dexterity<=0)){
			System.out.print("Please input a the correct value.\n dexterity (1-10):  ");
			dexterity = sc.nextInt();
			}
			points = points - dexterity;
			System.out.println("You have "+points+" remaining");
		}
		
		
		System.out.print("Intelligence (1-10): ");
		int Intelligence = sc.nextInt();
		if ((Intelligence<=10)&&(Intelligence>0)){
			points = points - Intelligence;
			System.out.println("You have "+points+" remaining");
		}
		else{
			while (Intelligence>10||(Intelligence<=0)){
			System.out.print("Please input a the correct value.\n Intelligence (1-10):  ");
			Intelligence = sc.nextInt();
			}
			points = points - Intelligence;
			System.out.println("You have "+points+" remaining");
		}
		
		
		System.out.print("Charisma (1-10): ");
		int Charisma = sc.nextInt();
		if ((Charisma<=10)&&(Charisma>0)){
			points = points - Charisma;
			System.out.println("You have "+points+" remaining");
		}
		else{
			while (Charisma>10||(Charisma<=0)){
			System.out.print("Please input a the correct value.\n Charisma (1-10):  ");
			Charisma = sc.nextInt();
			}
			points = points - Charisma;
			System.out.println("You have "+points+" remaining");
		}
		
		System.out.println();
		System.out.println("--------------------------------------------------");
		System.out.println("You are "+name+", the "+title+" of CVHS.");
		System.out.println("You're a "+choice+" with the following stats!");
		System.out.println("Strength - "+strength);
		System.out.println("Dexterity - "+dexterity);
		System.out.println("Intelligence - "+Intelligence);
		System.out.println("Charisma - "+Charisma);
		System.out.println();
		System.out.println("Good luck on your quest "+name+"!");
	}
}
