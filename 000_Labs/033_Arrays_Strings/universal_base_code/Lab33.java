/*
 *	Author: Kenji Ross 
 *  Date: 11/5/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class Lab33 {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		String [] stringArr;
		stringArr = new String[10];
		stringArr [0] = "Is this the real life? Is this just fantasy?";
		stringArr [1] = "Caught in a landslide, no escape from reality";
		stringArr [2] = "Open your eyes, look up to the skies and see";
		stringArr [3] = "I'm just a poor boy, I need no sympathy";
		stringArr [4] = "Because I'm easy come, easy go";
		stringArr [5] = "Little high, little low";
		stringArr [6] = "Any way the wind blows doesn't really matter to me, to me";
		stringArr [7] = "Mama, just killed a man";
		stringArr [8] = "Put a gun against his head, pulled my trigger, now he's dead";
		stringArr [9] = "Mama, life had just begun";
		int x = 0;
		while (x<10){
			System.out.println(stringArr[x]);
			x++;
		}

		
		
	}
}
