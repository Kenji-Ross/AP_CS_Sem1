/*
 *	Author: Kenji Ross 
 *  Date: 10/29/25
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class Donkey {
	public String name;

	public Donkey() {
		name = "Donkey";
	}

	public String getName(){
		return name;
	}

	public void interact(String shrek){
		System.out.println(shrek + ", parfaits may be the most delicious thing on the whole planet!");
		return;
	}



}
