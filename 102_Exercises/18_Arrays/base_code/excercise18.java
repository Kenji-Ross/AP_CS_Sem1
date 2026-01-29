/*
 *	Author:Kenji Ross
 *  Date:11/7/25
*/
import java.util.Scanner;

class excercise18 {
	public static void main(String args[]) {
		int[] arr1 = new int[1000];
		int[] arr2 = new int[1001];
        int counter = 0;
        int counter2 = 0;

        while (counter < 1000) {
            counter2 = counter2 + 3; 
            arr1[counter] = counter2;
            System.out.print(arr1[counter]+", ");
            counter++;
        }
        System.out.println("------------------------------------------------------------------");
        counter = 0;
        counter2 = 1000;
        while (counter < 1000) {
            arr2[counter] = counter2;
            System.out.print(arr2[counter]+", ");
			counter2 = counter2 - 1; 
            counter++;
        }
    }
}
