/*
 *  Author: Kenji Ross
 *  Date: 10/21/25
 */

import java.util.Scanner;

class HW9 {

    public static boolean checkPrime(int x) {
        int counter = 2;
        while (counter < x) {
            if (x % counter == 0) {
                return false;
            }
            counter ++ ;
        }
        return true;
    }
    
    public static void printPrimes(int limit) {
        int num = 2; // start checking from 2
        while (num < limit) {
            if (checkPrime(num)) {
                System.out.println(num);
            }
            num++;
        }
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int input = scanner.nextInt();

        System.out.println("Prime numbers less than " + input + ":");
        printPrimes(input);
    }
}