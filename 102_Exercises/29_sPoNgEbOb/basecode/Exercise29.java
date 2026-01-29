/*
 *	Author:Kenji ROss
 *  Date:1/12/26
*/
import java.util.*;

class Exercise29{
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence: ");
		String sentence= sc.nextLine();
		String answer ="";
		int count = 0;
		for (int i = 0;i < sentence.length(); i++){
			String letter = sentence.substring(i, i + 1);
			if (letter.equals(" ")) {
				answer =answer+ letter;
				count = 0;
			}
			else {
				if (count % 2 == 0){
					answer = answer + letter.toLowerCase();
				} else {
					answer= answer+ letter.toUpperCase();
				}
				count++;
			}
		}
		System.out.println(answer);
	}
}