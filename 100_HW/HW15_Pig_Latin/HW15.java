/*
   * Author:Kenji Ross
   * Date:12/11/25
   * Collaborator(s):none
*/
import java.util.Scanner;

class HW15 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a sentence: ");
		String str = sc.nextLine();
		int space = 0;
		String word = "";
		String sentence = "";
		while (str.indexOf(" ") != -1){
			space = str.indexOf(" ");
			word = str.substring(0,space);
			if (((word.substring(0,1).equals("a"))||(word.substring(0,1).equals("e"))||(word.substring(0,1).equals("i"))||(word.substring(0,1).equals("o"))||(word.substring(0,1).equals("u")))||((word.substring(0,1).equals("A"))||(word.substring(0,1).equals("E"))||(word.substring(0,1).equals("I"))||(word.substring(0,1).equals("O"))||(word.substring(0,1).equals("U")))){
				word = word + "-way";
			}
			else if (((!word.substring(0,1).equals("a"))&&(!word.substring(0,1).equals("i"))&&(!word.substring(0,1).equals("o"))&&(!word.substring(0,1).equals("e"))&&(!word.substring(0,1).equals("u")))&&((!word.substring(0,1).equals("A"))&&(!word.substring(0,1).equals("I"))&&(!word.substring(0,1).equals("O"))&&(!word.substring(0,1).equals("E"))&&(!word.substring(0,1).equals("U")))){
				while (((!word.substring(0,1).equals("a"))&&(!word.substring(0,1).equals("i"))&&(!word.substring(0,1).equals("o"))&&(!word.substring(0,1).equals("e"))&&(!word.substring(0,1).equals("u")))&&((!word.substring(0,1).equals("A"))&&(!word.substring(0,1).equals("I"))&&(!word.substring(0,1).equals("O"))&&(!word.substring(0,1).equals("E"))&&(!word.substring(0,1).equals("U")))){
					word = word.substring(1)+word.substring(0,1);
				}
				word = word+"ay";
			}
			System.out.print(word+" ");
			str = str.substring(space+1);
			
		}
		if (str.length() > 0) {
			word = str;
			if (word.substring(0,1).equals("a") || word.substring(0,1).equals("e") ||word.substring(0,1).equals("i") || word.substring(0,1).equals("o") ||word.substring(0,1).equals("u") ||word.substring(0,1).equals("A") || word.substring(0,1).equals("E") ||word.substring(0,1).equals("I") || word.substring(0,1).equals("O") ||word.substring(0,1).equals("U")) {
				word = word + "-way";
			} 
			else {
				while (!(word.substring(0,1).equals("a") || word.substring(0,1).equals("e") ||word.substring(0,1).equals("i") ||word.substring(0,1).equals("o") ||word.substring(0,1).equals("u") ||word.substring(0,1).equals("A") ||word.substring(0,1).equals("E") ||word.substring(0,1).equals("I") ||word.substring(0,1).equals("O") ||word.substring(0,1).equals("U"))) {
					word = word.substring(1) + word.substring(0,1);
				}
				word = word + "ay";
			}
			System.out.print(word);
		}
	}
}
