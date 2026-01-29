/*
 *	Author:  Kenji Ross
 *  Date: 10/29/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		String statement;
		Donkey donkey = new Donkey();
		Ogre shrek = new Ogre();
		if(shrek.isUgly()){
			statement = (shrek.name + " IS UGLY!");
		}
		// System.out.println(statement);
		donkey.interact(shrek.getName());
		int i;
		for(i = 0; i < 5; i++){
			shrek.interact(donkey.getName());
		}
		System.out.println("That printed out " + i + " times");

	}
}
