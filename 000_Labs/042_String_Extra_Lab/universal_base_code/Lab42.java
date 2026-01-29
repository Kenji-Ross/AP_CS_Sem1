/*
 *	Author: Kenji Ross 
 *  Date: 12/9/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class Lab42 {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a sentence: ");
		String str = sc.nextLine();
		int space = 0;
		String word = "" ;
		String sentence = "" ;
		while (str.indexOf(" ") != -1){
			space = str.indexOf(" ");
			word = str.substring(0,space);
			str = str.substring(space+1);
			sentence = word+" "+sentence;
		}
		System.out.print(str+" "+sentence);
	}
}
