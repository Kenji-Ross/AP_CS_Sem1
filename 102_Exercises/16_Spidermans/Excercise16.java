/*
	Author: Kenji Ross
	Date: 10/27/25
	Collaborator(s):none
*/

import pkg.*;
import java.util.*;

class Excercise16 {
	public static void main(String args[]) {
		// Your code goes below here
		Spiderman evan = new Spiderman("Evan", 67);
		Spiderman toby = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman Andew = new Spiderman("Andrew Garfield", 40);
		Spiderman Tom = new Spiderman("Tom Holland", 18, "The Vulture");
		
		evan.getAge();
		Tom.getActor();

		evan.setVillain("Japanese class");
		Andew.setVillain("Electro");
		evan.setAge(15);
		Tom.setAge(27);
		evan.fight();
		evan.printArt();
		
		
		
	}
}
