/*
 *	Author:  Kenji ROss
 *  Date: 11/13/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class Lab36 {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		
		int size = (int)(Math.random() * 150 + 51);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 100 + 1);
        }

		
		int min = Integer.MAX_VALUE;
        for (int i = 0; i < size; i++){
            if (arr[i] < min){
                min = arr[i];
            }
        }

		int max = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }

		int total = 0;
        for (int i = 0; i < size; i++) {
            total = total + arr[i];
        }
        double average = (double) total / size;
        
        System.out.print("The elements are: ");
    	System.out.println("------------------------------------");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("-------------------------------------");
        System.out.println("There are "+arr.length+" number of elemtents.");
		System.out.println("The maximum of "+arr.length+" random numbers is: "+max);
		System.out.println("The minimum of "+arr.length+" random numbers is: "+min);
		System.out.println("The average of "+arr.length+" random numbers is: "+average);
	}
}
