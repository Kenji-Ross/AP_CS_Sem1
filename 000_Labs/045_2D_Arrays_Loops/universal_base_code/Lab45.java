/*
 *	Author:  Kenji ROss
 *  Date: 1/13/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class Lab45 {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows would you like to make:");
		int rows = sc.nextInt();
		sc.nextLine();
		System.out.println("How many columns would you like to make:");
		int columns = sc.nextInt();
		sc.nextLine();
		int [][]arr = new int [rows][columns];
		for (int r = 0; r<arr.length; r++){
			for(int c = 0; c<arr[0].length; c++){
				arr[r][c] = (int)((Math.random()*10)+1);
			}
		}
		printchart(arr);
		System.out.println("What row should I get the average for?");
		int rownum = sc.nextInt()-1;
		sc.nextLine();
		System.out.println("The average of row "+rownum+" is:");
		System.out.println(printavgrow(rownum, arr));
		
		System.out.println();
		System.out.println("The average of the 2d array is:");
		System.out.println(gettotalavg(arr));
		
	}
	public static double printavgrow(int row, int [][] arr){
		int total = 0;
		double counter = 0;
		for(int c = 0; c<arr[0].length; c++){
			total = total + arr[row][c];
			counter++;
		}
		return (total/counter);
	}
	public static double gettotalavg(int [][]arr){
		double total = 0.0;
		int num = 0;
		for(int r=0; r<arr.length; r++){
			total += printavgrow(r,arr);
		}
		num = arr.length;
		return total/num;
	}
	public static void printchart(int [][]arr){
		for(int r = 0; r<arr.length; r++){
			for(int c = 0; c<arr[0].length; c++){
				System.out.print(arr[r][c]+" ");
			}
			System.out.println();
		}
	}
}
