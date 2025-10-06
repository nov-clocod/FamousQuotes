package com.pluralsight;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        Random random = new Random();

        String[] quotes = {
                "Growth begins the moment you stop fearing change and start learning from it.",
                "You don’t need all the answers—just the courage to ask better questions.",
                "Discipline turns small steps into great distances.",
                "Peace isn’t found in the absence of noise, but in the control of your focus.",
                "Every failure is a rehearsal for success—if you’re willing to listen to the lesson.",
                "Your energy introduces you before your words ever do.",
                "Dreams fade without effort, but effort never fades without purpose.",
                "Kindness doesn’t cost much, but it changes everything it touches.",
                "The hardest roads often lead to the calmest views.",
                "Don’t wait for motivation—build momentum, and motivation will follow."
        };

        boolean isRunning = true;

        while (isRunning) {
            try {
                System.out.println("Welcome to Famous Quote generator! Press 1 to choose a quote, Press 2 to randomly generate a quote: ");
                int choice = myScanner.nextInt();

                if (choice == 1) {
                    System.out.println("Choose a number between 1-10: ");
                    int quoteNumber = myScanner.nextInt();
                    myScanner.nextLine();

                    System.out.println(quotes[quoteNumber - 1]);

                    System.out.println("Do you want to see another quote?");
                    String anotherQuote = myScanner.nextLine();

                    if (anotherQuote.equalsIgnoreCase("Yes")) {
                        System.out.println();
                    } else {
                        isRunning = false;
                    }
                } else if(choice == 2) {
                    System.out.println(quotes[random.nextInt(1,11)]);
                }

            } catch (ArrayIndexOutOfBoundsException exception) {
                System.out.println("Invalid input, please choose a number between 1-10");
                System.out.println(exception.getMessage());
                exception.printStackTrace();
            }


        }

        myScanner.close();

    }
}
