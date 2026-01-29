/*
 *	Author:  Kenji Ross
 *  Date: 11/13/25
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	int example = 0;
	int arr [] = new int [1000];
	public BaseClass() {
		for (int i = 0; i<1000;i++){
			arr[i] = (int)(Math.random()*100+1);
		}
	}
	public void printinfo(){
		for (int i = 0; i<1000;i++){
			System.out.println(arr[i]);
		}
	}
}

