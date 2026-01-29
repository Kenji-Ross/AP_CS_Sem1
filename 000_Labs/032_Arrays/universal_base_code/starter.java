/*
 *	Author:  Kenji Ross
 *  Date: 11/5/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [] arr = new int[10];
		int counter = 0;
		int setter = 9;
		while (counter < 10){
			arr [counter] = setter;
			System.out.println(arr[counter]);
			setter --;
			counter ++;
		}
		
	}
}
