/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double item1 = 90.01;
        double item2 = 34.99;
        double item3 = 100.01;
        
        System.out.println("Welcome to the week old pantry!!");
        System.out.println("World famous");
        System.out.println("🍿 Stale popcorn 🍿 = $"+item1);
        System.out.println("🧅 Raw onions 🧅 = $"+item2);
        System.out.println("🥚 Hard boiled egg 🥚 = $"+item3);
        
        System.out.println();
        System.out.println("What is the name for the order?");
        String name = sc.nextLine();
        
        System.out.println("");
        System.out.println("How many orders of Stale popcorn do you want?");
        int quant1 = sc.nextInt();
        
        System.out.println("How many orders of Raw onions do you want?");
        int quant2 = sc.nextInt();
        
        System.out.println("How many orders of Hard boiled eggs do you want?");
        int quant3 = sc.nextInt();
        
        double answer1 = item1*quant1;
        double answer2 = +item2*quant2;
        double answer3 = item3*quant3;
        double total = answer1+answer2+answer3;
        System.out.println("Your total is "+ total);
        
        System.out.println("What percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        
        double tip = total * (tipPercent/100);
        double grandTotal = tip + total;
        
        while (tipPercent<50){
            System.out.println("Broke ass");
            System.out.println("How much do you actualy want to tip:");
            tipPercent = sc.nextDouble();
        }
        System.out.println(name +"'s Receipt");
        System.out.println("Stale popcorn x "+quant1);
        System.out.println("Raw onions x "+quant2);
        System.out.println("Hard boiled eggs x "+quant3);
        System.out.println("Tip ("+tipPercent+") = $"+tip);
        System.out.println("-------------------------------");
        System.out.println("Your total is "+ grandTotal);

	}
}
