/*
 *	Author:  Kenji Ross
 *  Date: 1/21/26
*/

import java.util.*;

class Lab45b {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Give me a word that you want in the crossword:");
		String word = sc.nextLine();
		String [][] arr = new String [word.length()+5][word.length()+5];
		int randway = (int)(Math.random()*3+1);
		String [] wordarr = new String [word.length()];
		int startx = 0;
		int starty = 0;
		for (int i = 0; i < wordarr.length; i++) {
			wordarr[i] = word.substring(i, i + 1);
		}
		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        if (randway==1){   //horiz
        	startx = randomX(arr, word.length());
        	starty = (int)(Math.random()*arr.length);
        	for (int i = 0; i<word.length(); i++){
				arr[starty][startx + i] = wordarr[i];
        	}
        }
        
        else if (randway==2){   //vert
        	starty = randomY(arr, word.length());
        	startx = (int)(Math.random()*arr.length);
        	for (int i = 0; i<word.length(); i++){
				arr[starty + i][startx] = wordarr[i];
        	}
        }
        
        else if (randway==3){   //diagonal
        	startx = randomX(arr, word.length());
        	starty = randomY(arr, word.length());
        	for (int i = 0; i<word.length(); i++){
				arr[starty + i][startx + i] = wordarr[i];
        	}
        }
        
        for (int r = 0; r < arr.length; r++) {
			for (int c = 0; c < arr[0].length; c++) {
				if (arr[r][c] == null) {
					arr[r][c] = letters[(int)(Math.random() * letters.length)];
				}
			}
		}
        
        
        
        for (String [] rows : arr){
        	for (String val : rows){
        		System.out.print(val+" ");
        	}
        	System.out.println();
        }
        

		
	}
	
	public static int randomX(String [][] arr, int wordlength){
		int randomx = (int)(Math.random() * (arr.length - wordlength));
		return randomx;
	}
	public static int randomY(String [][] arr, int wordlength){
		int randomy = (int)(Math.random() * (arr.length - wordlength));
		return randomy;
	}
}
