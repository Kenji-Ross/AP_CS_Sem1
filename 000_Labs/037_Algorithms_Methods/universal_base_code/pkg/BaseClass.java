/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	public BaseClass() {
		
	}
	public void toStringArray(int arr[]){
		for (int i = 0; i<arr.length; i++){
			System.out.println(arr[i]);
		}
	}
	public int getArrayAverage(int arr[]){
		int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i];
        }
        int average = (total/100);
        return average;
	}
	public int getArrayMax(int arr[]){
		int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
	}
	public int getArrayMin(int arr[]){
		int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] < min){
                min = arr[i];
            }
        }
        return min;
	}
}
