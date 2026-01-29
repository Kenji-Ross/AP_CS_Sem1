/*
 *	Author:Kenji Ross
 *  Date:9/9/25
 *	Collaborator(s): none
*/
import java.util.Scanner;

class java {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter a number: ");
		int num1 = sc.nextInt();
		System.out.println("");
		double num2 = num1;
		System.out.println("Here are the next 5 numbers!");
		System.out.println(num1+","+(num1+1)+","+(num1+2)+","+(num1+3)+","+(num1+4));
		System.out.println("Here are the next 5 multiples of "+num1+"!");
		System.out.println(num1+","+(num1*2)+","+(num1*3)+","+(num1*4)+","+(num1*5));
		System.out.println("Here is "+num1+" Divided by 100!");
		System.out.println(num2/100);
		System.out.println("Here is "+num1+" Divided by 10!");
		System.out.println(num2/10);

	}
}
