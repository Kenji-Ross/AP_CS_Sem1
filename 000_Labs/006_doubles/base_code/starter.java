/*
 *	Author:  Kenji Ross
 *  Date: 8/29/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		double F = 90;
		double C;
		C = (F-32)*5/9;
		System.out.println("The Celsius value for "+F+" degrees Fahrenheit is "+C+" degrees");
		F = 32;
		C = (F-32)*5/9;
		System.out.println("The Celsius value for "+F+" degrees Fahrenheit is "+C+" degrees");
	}
}
