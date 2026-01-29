/*
 *	Author:  kenji ross
 *  Date: 11/20/25
*/

import pkg.*;
import java.util.*;

class Lab38 {
	public static void main(String args[]) {
		// Your code goes below here
		Warrior wararr [] = new Warrior[100];
		Wizard wizarr [] = new Wizard[100];
		
		for (int i = 0; i < 100; i++){
			wararr[i] = new Warrior();
		}
		for (int i = 0; i < 100; i++){
			wizarr[i] = new Wizard();
		}
		int counterwiz = 0;
		int coutnerwar = 0;
		boolean wizcanattack = true;
		boolean warcanattack = true;
		while(true){
			if (wizarr[counterwiz].isDead()){
				counterwiz++;
				wizcanattack = false;
			}
			wizarr[counterwiz].attack(wararr[coutnerwar]);
			
			if (wararr[coutnerwar].isDead()){
				coutnerwar ++;
				warcanattack = false;
			}
			wararr[coutnerwar].attack(wizarr[counterwiz]);
			
			
			if (coutnerwar == 99){
				System.out.println("Wizards won with "+(100-counterwiz)+" left in their army.");
				break;
			}
			if (counterwiz == 99){
				System.out.println("Warriors won with "+(100-coutnerwar)+" left in their army.");
				break;
			}
		}
		
	}
}
