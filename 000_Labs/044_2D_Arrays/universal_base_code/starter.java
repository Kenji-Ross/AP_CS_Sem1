/*
 *	Author:  Kenji Ross
 *  Date: 1/13/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [][] arr = new int [2] [3];
		arr [0][0] = 1;
		arr [0][1] = 9;
		arr [0][2] = 6;
		arr [1][0] = 8;
		arr [1][1] = 3;
		arr [1][2] = 7;
		
		int x = arr [0][0];
		x = x + arr [0][1];
		x = x + arr [0][2];
		x = x + arr [1][0];
		x = x + arr [1][1];
		x = x + arr [1][2];
		System.out.print(x/9.0);
		
		
		
	}
}
