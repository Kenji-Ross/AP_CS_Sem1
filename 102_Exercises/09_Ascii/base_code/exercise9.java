/*
 *	Author:Kenji Ross
 *  Date:9/29/25
 *	Collaborator(s): none
*/

import java.util.Scanner;

class exercise9 {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Input a word");
	String word = sc.nextLine();
	if ((word).equals("Shark")||(word).equals("shark")){
		System.out.println("         /|       ");
		System.out.println("  ______/ |_________     /| ");
		System.out.println(" /  o                \\_/  |   ");
		System.out.println("vvvvvv                _\\  | ");
		System.out.println("^^^^^^        V      /   \\|");
		System.out.println(" \\_________________/ ");
	}
	else if ((word).equals("Rocket")||(word).equals("rocket")){
		System.out.println("                 ^              |      ");    
		System.out.println("                / \\        \\   ___  /  "); 
		System.out.println("             　/   \\          /   \\      "); 
		System.out.println("              |  O  |    --  |     | -- "); 
		System.out.println("              |  O  |         \\___/     "); 
		System.out.println("              |  O  |        /   |  \\  "); 
		System.out.println("              |  O  |               "); 
		System.out.println("              |  O  |               "); 
		System.out.println("             /       \\               "); 
		System.out.println("            /_________\\                  ");    
		System.out.println("            V^V^V^V^V^V"); 
		System.out.println("           V^V^V^V^V^V^V^"); 
	}
	else if ((word).equals("Spongebob")||(word).equals("spongebob")){
		System.out.println("      .--..--..--..--..--..--.");   
		System.out.println("    .' \\  (`._   (_)     _   \\");   
		System.out.println("  .'    |  '._)         (_)  |");   
		System.out.println("  \\ _.')\\      .----..---.   /");   
		System.out.println("  |(_.'  |    /    .-\\-.  \\  |");   
		System.out.println("  \\     0|    |   ( O| O) | o|");   
		System.out.println("   |  _  |  .--.____.'._.-.  |");   
		System.out.println("   \\ (_) | o         -` .-`  |");   
		System.out.println("    |    \\   |`-._ _ _ _ _\\ /");   
		System.out.println("    \\    |   |  `. |_||_|   |");   
		System.out.println("    | o  |    \\_      \\     |     -.   .-.");   
	 	System.out.println("    |.-.  \\     `--..-'   O |     `.`-' .'");   
		System.out.println("  _.'  .' |     `-.-'      /-.__   ' .-'");   
		System.out.println(".' `-.` '.|='=.='=.='=.='=|._/_ `-'.'");   
		System.out.println("`-._  `.  |________/\\_____|    `-.'");   
		System.out.println("   .'   ).| '=' '='\\/ '=' |");   
		System.out.println("   `._.`  '---------------'");   
		System.out.println("           //___\\   //___\\");   
		System.out.println("          ||       ||");   
		System.out.println("          ||_.-.   ||_.-.");   
		System.out.println("          (_.--__) (_.--__)");   
	}
}
}