package com.decodelabs.project1;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int targetNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("=====================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=====================================");
        System.out.println("Guess a number between 1 and 100.");

        while (guess != targetNumber) {

            System.out.print("\nEnter your guess: ");

            if (scanner.hasNextInt()) {

                guess = scanner.nextInt();
                attempts++;

                if (guess > targetNumber) {
                    System.out.println("Too High!");
                } else if (guess < targetNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("\nCongratulations!");
                    System.out.println("You guessed the correct number.");
                    System.out.println("Attempts: " + attempts);
                }

            } else {

                System.out.println("Invalid Input! Enter an integer.");
                scanner.next();
            }

        }

        scanner.close();

    }
}
