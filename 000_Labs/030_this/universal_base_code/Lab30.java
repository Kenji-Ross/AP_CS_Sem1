/*
 *	Author:  Kenji Ross
 *  Date: 10/29/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class Lab30 {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		PooleDwarf test = new PooleDwarf();
		PooleDwarf num1 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num2 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num3 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num4 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num5 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num6 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		PooleDwarf num7 = new PooleDwarf(randName(),(int)(Math.random()*(1000)+1));
		int counter = 0;
		if(num1.isSameName(num2.getName())){
			counter++;
		}
		if (num1.isSameName(num3.getName())){
			counter ++;
		}
		if (num1.isSameName(num4.getName())){
			counter ++;
		}
		if (num1.isSameName(num5.getName())){
			counter ++;
		}
		if (num1.isSameName(num6.getName())){
			counter ++;
		}
		if (num1.isSameName(num7.getName())){
			counter ++;
		}
		System.out.println(num1.getName()+" was the name with "+counter+" matches!");
	}
}
