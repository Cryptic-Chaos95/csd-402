
/*
 * Name: Christopher Burns
 * Date: December 13, 2026
 * Course: CSD-402
 * Assignment: Module 2
 * Purpose: Simulate a game of Rock-Paper-Scissors
 * between the user and the computer.
 */

import java.util.Scanner;
import java.util.Random;

public class Week2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Store the names of the available selections.
        String[] choices = {"Rock", "Paper", "Scissors"};

        // Generate a random computer selection from 1 to 3.
        int computerChoice = random.nextInt(3) + 1;

        int userChoice;

        // Display the game heading and available selections.
        System.out.println("Rock-Paper-Scissors");
        System.out.println("----------------------------");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        // Prompt the user and validate their selection.
        while (true) {

            System.out.print("\nEnter your selection (1-3): ");

            if (input.hasNextInt()) {

                userChoice = input.nextInt();

                if (userChoice >= 1 && userChoice <= 3) {
                    break;
                }

            } else {
                input.next();
            }

            System.out.println("Invalid selection. Please enter 1, 2, or 3.");
        }

        // Display both selections.
        System.out.println("\nGame Results");
        System.out.println("----------------------------");
        System.out.println("Computer selected: " + choices[computerChoice - 1]);
        System.out.println("You selected:      " + choices[userChoice - 1]);

        // Determine and display the winner.
        if (userChoice == computerChoice) {

            System.out.println("Result: It's a tie!");

        } else if ((userChoice == 1 && computerChoice == 3) ||
                   (userChoice == 2 && computerChoice == 1) ||
                   (userChoice == 3 && computerChoice == 2)) {

            System.out.println("Result: You win!");

        } else {

            System.out.println("Result: Computer wins!");
        }

        input.close();
    }
}
