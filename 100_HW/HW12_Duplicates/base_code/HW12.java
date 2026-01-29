/*
 *	Author:Kenji Ross
 *  Date:11/15/25
 * 	Collaborator(s): none
*/

import java.util.*;

class HW12 {
	public static void main(String args[]) {
		int arr [] = new int [20];
		System.out.println("---------------------------------------------");
		System.out.println("Here are the 20 numbers");
		for (int i =0; i<20; i++){
			arr[i] = (int)(Math.random()*10+1);
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("---------------------------------------------");
		
		int duplicate = (int)(Math.random()*10+1);
		System.out.println("The random number to look for is "+duplicate);
		int counter = 0;
		for (int i =0; i<20; i++){
			if (arr[i] == duplicate){
				System.out.println("Duplicate found at index "+i);
				counter ++;
			}
		}
		System.out.println("Total number of duplicates for "+duplicate+" is "+counter);
		
		System.out.println("---------------------------------------------");
		System.out.println("Looking for two in a row: ");
		for (int i = 1; i < 20; i++) {
            if (arr[i] == arr[i - 1]) {
                System.out.println("Two in a row found at indices "+(i-1)+" and "+i+". Number: "+arr[i]);
            }
        }
	}
}
