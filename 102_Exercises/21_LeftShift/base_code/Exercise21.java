/*
 *	Author:kenji ross
 *  Date:11/12/25
*/
import java.util.Scanner;

class Exercise21 {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
	}

	public static void printArray(String[] arr){
		for (int counter = 0; counter<arr.length; counter++){
			System.out.print(arr[counter]+", ");
		}
		System.out.println();
	}

	public static void leftShift(String [] arr){
		String temp = arr[0];
		for (int counter = 0; counter<arr.length-1; counter++){
			arr[counter] = arr[counter+1];
			System.out.print(arr[counter]);
			
		}
		arr[arr.length-1] = temp;
		System.out.println(arr[arr.length-1]);
	}

	public static void leftShift(String [] arr, int num){
		for (int i = 0; i < num; i++) {
			leftShift(arr);
		}
	}
}
