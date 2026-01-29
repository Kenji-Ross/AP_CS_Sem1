/*
 *	Author: Kenji ROss
 *  Date: 11/13/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int arr [] = new int[1000];
		int counter = 0;
		while (counter<1000){
			arr[counter] = (int)(Math.random()*100+1);
			counter ++;
		}
		counter = 0;
		while (counter <1000){
			System.out.println(arr[counter]);
			counter ++;
		}
		
		
	}
}
