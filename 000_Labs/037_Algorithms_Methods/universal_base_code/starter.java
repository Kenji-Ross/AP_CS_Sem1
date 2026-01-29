/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int arr[] = new int [100];
		for (int i = 0; i<arr.length; i++){
			arr[i] = (int)(Math.random()*100+1);
		}
		BaseClass x = new BaseClass();
		x.toStringArray(arr);
		System.out.println("The maximum of 1000 random numbers is: "+x.getArrayMax(arr));
		System.out.println("The minimum of 1000 random numbers is: "+x.getArrayMin(arr));
		System.out.println("The average of 1000 random numbers is: "+x.getArrayAverage(arr));
		
		
	}
}
