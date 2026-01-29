/*
 *	Author:Kenji Ross
 *  Date:10/19/25
 *	Collaborator(s):none
*/

import java.util.Scanner;
import java.util.Scanner;

public class starter {

    public static int getObject() {
        return (int)(Math.random() * 3) + 1;
    }

    public static String numberToChoice(int num) {
        if (num == 1) {
            return "rock";
        } else if (num == 2) {
            return "paper";
        } else {
            return "scissors";
        }
    }

    public static int choiceToNumber(String choice) {
        if (choice.equals("rock")) {
            return 1;
        } else if (choice.equals("paper")) {
            return 2;
        } else if (choice.equals("scissors")) {
            return 3;
        } else {
            return -1;
        }
    }

    public static int compare2(int player1, int player2) {
        if (player1 == player2) {
            return 0;
        } 
        else if ((player1 == 1 && player2 == 3) ||(player1 == 2 && player2 == 1) ||(player1 == 3 && player2 == 2)) {
            return 1;
        } 
        else {
            return 2;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepPlaying = true;

        while (keepPlaying) {
            System.out.println("Would you like to play? (yes/no/done)");
            String response = scanner.nextLine();

            if (response.equals("yes")) {
                int userChoice = -1;
                while (userChoice == -1) {
                    System.out.println("Enter rock, paper, or scissors:");
                    String input = scanner.nextLine();
                    userChoice = choiceToNumber(input);
                    if (userChoice == -1) {
                        System.out.println("Invalid choice. Try again.");
                    }
                }

                int computerChoice = getObject();
                System.out.println("Computer chose: " + numberToChoice(computerChoice));

                int result = compare2(userChoice, computerChoice);
                if (result == 0) {
                    System.out.println("It's a tie!");
                } else if (result == 1) {
                    System.out.println("You win!");
                } else {
                    System.out.println("Computer wins!");
                }

            } else if (response.equals("no")) {
                System.out.println("How many times should the computer play against itself?");
                String input = scanner.nextLine();
                int rounds = 0;
                boolean valid = false;

                while (!valid) {
                    int i = 0;
                    boolean isNumber = true;
                    while (i < input.length()) {
                        char c = input.charAt(i);
                        if (c < '0' || c > '9') {
                            isNumber = false;
                            break;
                        }
                        i = i + 1;
                    }

                    if (isNumber && input.length() > 0) {
                        rounds = Integer.parseInt(input);
                        if (rounds > 0) {
                            valid = true;
                        } else {
                            System.out.println("Please enter a number greater than 0:");
                            input = scanner.nextLine().trim();
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number:");
                        input = scanner.nextLine().trim();
                    }
                }

                int p1Wins = 0;
                int p2Wins = 0;
                int ties = 0;
                int count = 0;

                while (count < rounds) {
                    int p1 = getObject();
                    int p2 = getObject();
                    int result = compare2(p1, p2);

                    if (result == 0) {
                        ties = ties + 1;
                    } else if (result == 1) {
                        p1Wins = p1Wins + 1;
                    } else {
                        p2Wins = p2Wins + 1;
                    }

                    count = count + 1;
                }

                System.out.println("Computer vs Computer results after " + rounds + " rounds:");
                System.out.println("Player 1 wins: " + p1Wins);
                System.out.println("Player 2 wins: " + p2Wins);
                System.out.println("Ties: " + ties);

            } else if (response.equals("done")) {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            } else {
                System.out.println("Invalid input. Please type yes, no, or done.");
            }
        }

        scanner.close();
    }
}
