/*
 *	Author:kenji Ross
 *  Date:10/21/25
 * 	Collaborator(s):none
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class Excercise15 {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		
		Employee DwightSchrute = new Employee(1987 ,"Dwight" ,"Schrute" , 4416.66);
		DwightSchrute.employeeToString();
		
		Employee JimHalpert = new Employee(2427, "Jim" , "Halpert", 4416.66);
		JimHalpert.employeeToString();
		
		Employee PamBeesly = new Employee(2011, "Pam", "Beesly", 2250);
		PamBeesly.employeeToString();
		
		Employee Evan = new Employee(123456, "Evan", "Homeless", -10);
		Evan.employeeToString();
		
		DwightSchrute.raiseSalary(23);
		JimHalpert.raiseSalary(67);
		PamBeesly.raiseSalary(130);
		Evan.raiseSalary(1000);
		
		michael.employeeToString();
		System.out.println("Annual Salary "+michael.getAnnualSalary());
		DwightSchrute.employeeToString();
		System.out.println("Annual Salary "+DwightSchrute.getAnnualSalary());
		JimHalpert.employeeToString();
		System.out.println("Annual Salary "+JimHalpert.getAnnualSalary());
		PamBeesly.employeeToString();
		System.out.println("Annual Salary "+PamBeesly.getAnnualSalary());
		Evan.employeeToString();
		System.out.println("Annual Salary "+Evan.getAnnualSalary());
	}
}
